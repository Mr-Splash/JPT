import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import org.antlr.v4.gui.TreeViewer;

import javax.swing.*;
import java.util.*;

public class ExibirArvoreJPT4 {

    // ------------------ TABELA DE SÍMBOLOS E SCANNER ------------------
    private static final Map<String, Object> tabela = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    // ----------------------------- MAIN ------------------------------
    public static void main(String[] args) throws Exception {

        System.out.println(">>> Programa iniciou corretamente!");
        System.out.flush();

        if (args.length == 0) {
            System.err.println("ERRO: Informe o arquivo de entrada.");
            return;
        }

        CharStream cs = CharStreams.fromFileName(args[0]);
        JPT4Lexer lexer = new JPT4Lexer(cs);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        JPT4Parser parser = new JPT4Parser(tokens);

        // Gera árvore sintática
        JPT4Parser.ProgramaContext programa = parser.programa();

        System.out.println(">>> Árvore gerada com sucesso!");
        System.out.flush();

        // Abre a janela da árvore
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Árvore Sintática - JPT4");
            TreeViewer viewer = new TreeViewer(Arrays.asList(parser.getRuleNames()), programa);
            viewer.setScale(1.2);

            frame.add(viewer);
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setVisible(true);
        });

        System.out.println(">>> Janela aberta!");
        System.out.flush();

        // Agora executa o programa interpretado
        System.out.println(">>> Executando programa...");
        executarPrograma(programa);
    }

    // --------------------------- EXECUÇÃO ------------------------------
    private static void executarPrograma(JPT4Parser.ProgramaContext programa) {
    for (ParseTree child : programa.children) {
        executarComando(child);
    }
}


    private static void executarComando(ParseTree node) {

    if (node instanceof JPT4Parser.DeclaracaoContext)
        declarar((JPT4Parser.DeclaracaoContext) node);

    else if (node instanceof JPT4Parser.AtribuicaoContext)
        atribuir((JPT4Parser.AtribuicaoContext) node);

    else if (node instanceof JPT4Parser.SeContext)
        executarSe((JPT4Parser.SeContext) node);

    else if (node instanceof JPT4Parser.EnquantoContext)
        executarEnquanto((JPT4Parser.EnquantoContext) node);

    else if (node instanceof JPT4Parser.LeituraContext)
        executarLeitura((JPT4Parser.LeituraContext) node);

    else if (node instanceof JPT4Parser.EscritaContext)
        executarEscrita((JPT4Parser.EscritaContext) node);

    else if (node instanceof JPT4Parser.BlocoContext)
        executarBloco((JPT4Parser.BlocoContext) node);

    else if (node.getChildCount() > 0) {
        // fallback — importante para encapsulamento dentro de ComandoContext
        executarComando(node.getChild(0));
    }
}


    // ---------------------- DECLARAÇÃO ----------------------
    private static void declarar(JPT4Parser.DeclaracaoContext node) {
        String tipo = node.getChild(0).getText();
        String id = node.getChild(1).getText();

        Object inicial = switch (tipo) {
            case "inteiro" -> 0;
            case "real" -> 0.0;
            case "booleano" -> false;
            default -> null;
        };

        tabela.put(id, inicial);
    }

    // ---------------------- ATRIBUIÇÃO ----------------------
    private static void atribuir(JPT4Parser.AtribuicaoContext node) {
        String id = node.getChild(0).getText();
        Object valor = avaliar(node.getChild(2));
        tabela.put(id, valor);
    }

    // ---------------------- IF / ELSE ----------------------
    private static void executarSe(JPT4Parser.SeContext node) {

    boolean cond = toBoolean(avaliar(node.expressao()));

    if (cond) {
        executarPossivelComando(node.comando(0));  // trecho "entao"
    } else if (node.comando().size() > 1) {
        executarPossivelComando(node.comando(1));  // trecho "senao"
    }
}


    private static void executarPossivelComando(ParseTree cmd) {
        if (cmd instanceof JPT4Parser.ComandoContext)
            executarComando((JPT4Parser.ComandoContext) cmd);
        else if (cmd instanceof JPT4Parser.BlocoContext)
            executarBloco((JPT4Parser.BlocoContext) cmd);
    }

    // ---------------------- WHILE ----------------------
    private static void executarEnquanto(JPT4Parser.EnquantoContext node) {

    while (toBoolean(avaliar(node.expressao()))) {
        executarPossivelComando(node.comando());
    }
}


    // ---------------------- LEIA ----------------------
    private static void executarLeitura(JPT4Parser.LeituraContext node) {
        String id = node.getChild(2).getText();
        System.out.print("Digite valor para " + id + ": ");
        String lido = scanner.nextLine();

        Object atual = tabela.get(id);
        Object valor;

        if (atual instanceof Integer) valor = Integer.parseInt(lido);
        else if (atual instanceof Double) valor = Double.parseDouble(lido);
        else if (atual instanceof Boolean) valor = Boolean.parseBoolean(lido);
        else valor = lido.contains(".") ? Double.parseDouble(lido) : Integer.parseInt(lido);

        tabela.put(id, valor);
    }

    // ---------------------- ESCREVA ----------------------
    private static void executarEscrita(JPT4Parser.EscritaContext node) {
        Object valor = avaliar(node.getChild(2));
        System.out.println(valor);
    }

    // ---------------------- BLOCO ----------------------
    private static void executarBloco(JPT4Parser.BlocoContext bloco) {
        for (int i = 1; i < bloco.getChildCount() - 1; i++) {
            ParseTree f = bloco.getChild(i);
            if (f instanceof JPT4Parser.ComandoContext)
                executarComando((JPT4Parser.ComandoContext) f);
        }
    }

    // ---------------------- EXPRESSÕES ----------------------
    private static Object avaliar(ParseTree node) {
        if (node == null) return null;

        if (node instanceof JPT4Parser.ExpressaoContext)
            return avaliar(node.getChild(0));

        if (node instanceof JPT4Parser.ComparacaoContext) {
            Object left = avaliar(node.getChild(0));
            for (int i = 1; i < node.getChildCount(); i += 2) {
                left = operarComparacao(left, avaliar(node.getChild(i + 1)),
                                        node.getChild(i).getText());
            }
            return left;
        }

        if (node instanceof JPT4Parser.SomaContext) {
            Object left = avaliar(node.getChild(0));
            for (int i = 1; i < node.getChildCount(); i += 2) {
                left = operarAritmetica(left, avaliar(node.getChild(i + 1)),
                                        node.getChild(i).getText());
            }
            return left;
        }

        if (node instanceof JPT4Parser.MultContext) {
            Object left = avaliar(node.getChild(0));
            for (int i = 1; i < node.getChildCount(); i += 2) {
                left = operarAritmetica(left, avaliar(node.getChild(i + 1)),
                                        node.getChild(i).getText());
            }
            return left;
        }

        if (node instanceof JPT4Parser.AtomContext) {
            if (node.getChildCount() == 3) // ( expressao )
                return avaliar(node.getChild(1));

            ParseTree child = node.getChild(0);

            if (child instanceof JPT4Parser.NumeroContext) {
                String txt = child.getText();
                return txt.contains(".") ? Double.parseDouble(txt)
                                         : Integer.parseInt(txt);
            }

            if (child instanceof JPT4Parser.BooleanoContext)
                return child.getText().equals("verdadeiro");

            if (child instanceof TerminalNode) {
                String nome = child.getText();
                if (tabela.containsKey(nome)) return tabela.get(nome);
                if (nome.matches("[0-9]+")) return Integer.parseInt(nome);
                if (nome.matches("[0-9]+\\.[0-9]+")) return Double.parseDouble(nome);
            }
        }

        if (node instanceof TerminalNode) {
            String t = node.getText();
            if (t.matches("[0-9]+")) return Integer.parseInt(t);
            if (t.matches("[0-9]+\\.[0-9]+")) return Double.parseDouble(t);
            if (t.equals("verdadeiro")) return true;
            if (t.equals("falso")) return false;
        }

        if (node.getChildCount() > 0)
            return avaliar(node.getChild(0));

        return null;
    }

    // ---------------------- OPERADORES ----------------------
    private static Object operarAritmetica(Object a, Object b, String op) {
        double x = ((Number) a).doubleValue();
        double y = ((Number) b).doubleValue();

        return switch (op) {
            case "+" -> x + y;
            case "-" -> x - y;
            case "*" -> x * y;
            case "/" -> x / y;
            default -> null;
        };
    }

    private static Object operarComparacao(Object a, Object b, String op) {
        if (a instanceof Boolean || b instanceof Boolean) {
            boolean x = toBoolean(a);
            boolean y = toBoolean(b);
            return switch (op) {
                case "==" -> x == y;
                case "!=" -> x != y;
                default -> false;
            };
        }

        double x = ((Number) a).doubleValue();
        double y = ((Number) b).doubleValue();

        return switch (op) {
            case ">" -> x > y;
            case "<" -> x < y;
            case ">=" -> x >= y;
            case "<=" -> x <= y;
            case "==" -> x == y;
            case "!=" -> x != y;
            default -> null;
        };
    }

    private static boolean toBoolean(Object v) {
        if (v instanceof Boolean) return (boolean) v;
        if (v instanceof Number) return ((Number) v).doubleValue() != 0.0;
        return v != null;
    }
}
