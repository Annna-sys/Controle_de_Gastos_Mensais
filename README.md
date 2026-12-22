# Controle de Gastos Mensais

Programa de console em Java para controlar os gastos do mês. O usuário informa um orçamento e vai lançando os gastos um por um. No final, o programa mostra um resumo e avisa se o orçamento foi respeitado ou estourado.

Projeto desenvolvido para praticar os conceitos iniciais da linguagem Java, com destaque para os laços de repetição.

## Funcionalidades

- Define um orçamento mensal
- Permite lançar vários gastos, um por um, até o usuário digitar 0 para encerrar
- Calcula o total gasto, a quantidade de gastos e a média por gasto
- Compara o total com o orçamento e informa se ficou dentro ou estourou
- Mostra quanto sobrou (quando ficou dentro) ou quanto passou (quando estourou)

## Conceitos de Java aplicados

- Estrutura de uma aplicação Java (classe e método `main`)
- Variáveis e tipos básicos (`double` e `int`)
- Entrada de dados com `Scanner`
- Expressões aritméticas e padrão acumulador (`+=`, `++`)
- **Laço de repetição** (`while`) com `break`
- Estruturas de decisão (`if` / `else`)
- Saída de dados formatada com `printf`

## Como funciona

1. O programa pergunta o orçamento do mês.
2. Em seguida, pede os gastos um por um.
3. Para encerrar o lançamento, basta digitar `0`.
4. O programa mostra o total, a quantidade, a média e a comparação com o orçamento.

## Como executar

**Pelo IntelliJ IDEA:** abra o projeto e rode a classe `Main` (botão de play ou `Shift + F10`).

**Pelo terminal:**

1. Tenha o JDK instalado (versão 21 ou superior).
2. Compile:
   ```
   javac Main.java
   ```
3. Execute:
   ```
   java Main
   ```

Use ponto nos números decimais (ex: `200.50`) e digite `0` para encerrar o lançamento de gastos.

## Exemplo de uso

```
Qual é o seu orçamento do mês?1000
digite o valor do gasto (ou 0 para terminar): 200
digite o valor do gasto (ou 0 para terminar): 350
digite o valor do gasto (ou 0 para terminar): 150
digite o valor do gasto (ou 0 para terminar): 0
Total gasto: 700.00
Quantidade de gastos: 3
Media por gasto: 233.33
Voce ficou dentro do orcamento.
Sobrou 300.00 do orcamento.
```

## Autora

Anna Clara Santos Cavalcante
[github.com/Annna-sys](https://github.com/Annna-sys)
