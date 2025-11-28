// Generated from JPT4.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link JPT4Parser}.
 */
public interface JPT4Listener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#programa}.
	 * @param ctx the parse tree
	 */
	void enterPrograma(JPT4Parser.ProgramaContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#programa}.
	 * @param ctx the parse tree
	 */
	void exitPrograma(JPT4Parser.ProgramaContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#comando}.
	 * @param ctx the parse tree
	 */
	void enterComando(JPT4Parser.ComandoContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#comando}.
	 * @param ctx the parse tree
	 */
	void exitComando(JPT4Parser.ComandoContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#declaracao}.
	 * @param ctx the parse tree
	 */
	void enterDeclaracao(JPT4Parser.DeclaracaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#declaracao}.
	 * @param ctx the parse tree
	 */
	void exitDeclaracao(JPT4Parser.DeclaracaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#atribuicao}.
	 * @param ctx the parse tree
	 */
	void enterAtribuicao(JPT4Parser.AtribuicaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#atribuicao}.
	 * @param ctx the parse tree
	 */
	void exitAtribuicao(JPT4Parser.AtribuicaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#se}.
	 * @param ctx the parse tree
	 */
	void enterSe(JPT4Parser.SeContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#se}.
	 * @param ctx the parse tree
	 */
	void exitSe(JPT4Parser.SeContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#enquanto}.
	 * @param ctx the parse tree
	 */
	void enterEnquanto(JPT4Parser.EnquantoContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#enquanto}.
	 * @param ctx the parse tree
	 */
	void exitEnquanto(JPT4Parser.EnquantoContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#leitura}.
	 * @param ctx the parse tree
	 */
	void enterLeitura(JPT4Parser.LeituraContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#leitura}.
	 * @param ctx the parse tree
	 */
	void exitLeitura(JPT4Parser.LeituraContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#escrita}.
	 * @param ctx the parse tree
	 */
	void enterEscrita(JPT4Parser.EscritaContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#escrita}.
	 * @param ctx the parse tree
	 */
	void exitEscrita(JPT4Parser.EscritaContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#bloco}.
	 * @param ctx the parse tree
	 */
	void enterBloco(JPT4Parser.BlocoContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#bloco}.
	 * @param ctx the parse tree
	 */
	void exitBloco(JPT4Parser.BlocoContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void enterExpressao(JPT4Parser.ExpressaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#expressao}.
	 * @param ctx the parse tree
	 */
	void exitExpressao(JPT4Parser.ExpressaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#comparacao}.
	 * @param ctx the parse tree
	 */
	void enterComparacao(JPT4Parser.ComparacaoContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#comparacao}.
	 * @param ctx the parse tree
	 */
	void exitComparacao(JPT4Parser.ComparacaoContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#soma}.
	 * @param ctx the parse tree
	 */
	void enterSoma(JPT4Parser.SomaContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#soma}.
	 * @param ctx the parse tree
	 */
	void exitSoma(JPT4Parser.SomaContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#mult}.
	 * @param ctx the parse tree
	 */
	void enterMult(JPT4Parser.MultContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#mult}.
	 * @param ctx the parse tree
	 */
	void exitMult(JPT4Parser.MultContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#atom}.
	 * @param ctx the parse tree
	 */
	void enterAtom(JPT4Parser.AtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#atom}.
	 * @param ctx the parse tree
	 */
	void exitAtom(JPT4Parser.AtomContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#numero}.
	 * @param ctx the parse tree
	 */
	void enterNumero(JPT4Parser.NumeroContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#numero}.
	 * @param ctx the parse tree
	 */
	void exitNumero(JPT4Parser.NumeroContext ctx);
	/**
	 * Enter a parse tree produced by {@link JPT4Parser#booleano}.
	 * @param ctx the parse tree
	 */
	void enterBooleano(JPT4Parser.BooleanoContext ctx);
	/**
	 * Exit a parse tree produced by {@link JPT4Parser#booleano}.
	 * @param ctx the parse tree
	 */
	void exitBooleano(JPT4Parser.BooleanoContext ctx);
}