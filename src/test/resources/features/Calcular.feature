# language: pt
Funcionalidade: Calculos

  Esquema do Cenario: Calculo entre dois numeros
    Dado que acesso a Calculadora
    E faco a <operacao> de <num1> e <num2>
    Quando clico no botao igual
    Entao verifico que o <resultado>

    Exemplos:
      | operacao    | num1 | num2 | resultado |
      | somar       |    1 |    2 |         3 |
      | somar       |    5 |    7 |        12 |
      | subtrair    |    9 |    3 |         6 |
      | subtrair    |   50 |   20 |        30 |
      | multiplicar |    2 |    3 |         6 |
      | multiplicar |    8 |    4 |        32 |
      | dividir     |    6 |    3 |         2 |
      | dividir     |   60 |    5 |        12 |
