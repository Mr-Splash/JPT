grammar JPT4;

// --------------------- PARSER ---------------------

programa
    : comando* EOF
    ;

comando
    : declaracao
    | atribuicao
    | se
    | enquanto
    | leitura
    | escrita
    | bloco
    ;

declaracao
    : 'inteiro' ID ';'
    | 'real' ID ';'
    | 'booleano' ID ';'
    ;

atribuicao
    : ID '=' expressao ';'
    ;

se
    : 'se' '(' expressao ')' 'entao' comando ('senao' comando)?
    ;

enquanto
    : 'enquanto' '(' expressao ')' 'faca' comando
    ;

leitura
    : 'leia' '(' ID ')' ';'
    ;

escrita
    : 'escreva' '(' expressao ')' ';'
    ;

bloco
    : '{' comando* '}'
    ;

// EXPRESSÕES COM PRECEDÊNCIA
expressao
    : comparacao
    ;

comparacao
    : soma ( ( '>' | '<' | '>=' | '<=' | '==' | '!=' ) soma )*
    ;

soma
    : mult ( ( '+' | '-' ) mult )*
    ;

mult
    : atom ( ( '*' | '/' ) atom )*
    ;

atom
    : '(' expressao ')'
    | numero
    | booleano
    | ID
    ;

numero
    : INT
    | REAL
    ;

booleano
    : 'verdadeiro'
    | 'falso'
    ;

// --------------------- LEXER ---------------------

ID      : [a-zA-Z_] [a-zA-Z0-9_]* ;
INT     : [0-9]+ ;
REAL    : [0-9]+ '.' [0-9]+ ;

// IGNORAR
WS          : [ \t\r\n]+ -> skip ;
COMENTARIO  : '//' ~[\r\n]* -> skip ;
