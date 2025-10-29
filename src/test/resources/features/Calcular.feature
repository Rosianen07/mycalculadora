# language: pt
Funcionalidade: Calculos

  Esquema do Cenario: Calculo entre dois numeros
    Dado que acesso a Calculadora
    E faco a "<operacao>" de <num1> e <num2>
    Quando clico no botao igual
    Entao verifico o <resultado>

    Exemplos:
      | operacao    | num1 | num2 | resultado |
      | somar       |    8 |    2 |        10 |
      | subtrair    |    9 |    5 |         4 |
      | multiplicar |    6 |    7 |        42 |
      | dividir     |    3 |    3 |         1 |
