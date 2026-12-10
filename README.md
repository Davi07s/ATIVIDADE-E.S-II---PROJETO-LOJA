# Projeto Loja — Testes Automatizados

Projeto desenvolvido como atividade acadêmica para praticar **testes automatizados em Java utilizando JUnit 5 e Maven**, com análise das regras de negócio, testes de valores-limite, classes de equivalência, tabela de decisão e cobertura de código com JaCoCo.

## Objetivo

Verificar se os métodos da classe `LojaService` atendem às regras de negócio especificadas na atividade.

Os testes foram desenvolvidos considerando os requisitos definidos no enunciado, sem utilizar a implementação original como referência para determinar os resultados esperados.

## Tecnologias utilizadas

- Java 21
- Maven
- JUnit 5
- JaCoCo
- IntelliJ IDEA

## Relatório da atividade

O relatório completo, contendo os casos de teste,
resultados e análise das divergências, está disponível abaixo:

[📄 Visualizar relatório em PDF]([Projeto_Loja_testes.pdf](docs/Projeto_Loja_testes.pdf))

## Estrutura do projeto

```text
projeto-loja/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── .../
│   │           └── LojaService.java
│   └── test/
│       └── java/
│           └── .../
│               └── LojaServiceTest.java
├── pom.xml
└── README.md
```

## Métodos testados

### 1. calcularDesconto(double valor)

Verifica o desconto aplicado de acordo com o valor da compra.

| Valor da compra | Desconto |
|---|---:|
| Abaixo de R$ 100,00 | 0% |
| De R$ 100,00 até R$ 199,99 | 5% |
| A partir de R$ 200,00 | 10% |

Foram utilizados testes com valores abaixo, exatamente nos limites e acima dos limites das faixas.

### 2. calcularFrete(double valor, boolean clientePremium)

Verifica o valor do frete conforme o total da compra e a categoria do cliente.

| Condição | Frete |
|---|---:|
| Compra a partir de R$ 300,00 | Grátis |
| Abaixo de R$ 300,00 — cliente premium | R$ 10,00 |
| Abaixo de R$ 300,00 — cliente comum | R$ 20,00 |

### 3. validarCupom(String codigo, double valor, boolean expirado)

Valida a aplicação de um cupom promocional.

O cupom é válido somente quando todas as condições são atendidas:

- Código exatamente igual a `PROMO10`;
- Valor da compra igual ou superior a R$ 100,00;
- Cupom não expirado.

### 4. autorizarCompra(boolean autenticado, boolean estoqueDisponivel, boolean pagamentoAprovado)

Verifica se uma compra pode ser autorizada.

A autorização ocorre somente quando:

- O cliente está autenticado;
- Existe estoque disponível;
- O pagamento foi aprovado.

Foi utilizada uma tabela de decisão com as oito combinações possíveis das três condições.

## Testes automatizados

Os testes foram implementados em `LojaServiceTest.java`, utilizando JUnit 5 e testes parametrizados.

A estrutura segue o padrão **Arrange, Act e Assert (AAA)**:

1. **Arrange:** preparação dos dados de entrada e resultados esperados.
2. **Act:** execução do método testado.
3. **Assert:** comparação entre o resultado obtido e o esperado.

Para comparações de valores `double`, foi utilizada uma tolerância de `0.0001`.

## Resultados dos testes

Execução realizada com o comando:

```bash
mvn test
```

<details>
<summary>Resultado da execução</summary>

| Resultado | Quantidade |
|---|---:|
| Testes executados | 31 |
| Aprovados | 27 |
| Falhas | 4 |
| Erros | 0 |
| Ignorados | 0 |

</details>

### Divergências identificadas

Os quatro testes que falharam indicaram divergências entre a implementação original e as regras de negócio especificadas.

| Método | Problema identificado |
|---|---|
| `calcularDesconto` | O limite de R$ 200,00 não recebe o desconto de 10% esperado. |
| `validarCupom` | O código do cupom é aceito sem diferenciação entre letras maiúsculas e minúsculas. |
| `autorizarCompra` | A compra pode ser autorizada mesmo quando o estoque não está disponível ou o pagamento não foi aprovado, em determinadas combinações. |

**Importante:** as falhas foram mantidas intencionalmente. Os resultados esperados dos testes não foram alterados para fazer a implementação original passar.

O objetivo da atividade é identificar possíveis defeitos, e não modificar o comportamento esperado para se adequar ao código existente.

## JaCoCo — Cobertura de código

O projeto utiliza o JaCoCo para instrumentar e analisar a cobertura dos testes.

A configuração contempla a geração do relatório no ciclo de vida do Maven. Entretanto, na execução realizada, o processo foi interrompido pelas falhas do Surefire antes da etapa de geração do relatório.

Por esse motivo, não são apresentados percentuais de cobertura sem uma medição efetivamente concluída.

Quando gerado, o relatório estará disponível em:

```text
target/site/jacoco/index.html
```

## Como executar

### Pré-requisitos

- JDK 21 ou compatível com a configuração do projeto;
- Maven instalado ou Maven Wrapper configurado.

### Executar os testes

Na raiz do projeto:

```bash
mvn test
```

### Executar a verificação completa

```bash
mvn clean verify
```

### Consultar o relatório JaCoCo

Após uma execução que alcance a etapa de geração do relatório, abra:

```text
target/site/jacoco/index.html
```

## Conclusão

A atividade demonstra a importância dos testes automatizados na verificação de regras de negócio.

A utilização de classes de equivalência, valores-limite, testes parametrizados e tabelas de decisão permitiu identificar divergências na implementação original.

Também evidencia que **atingir 100% de cobertura de código não garante, necessariamente, que o sistema esteja correto**. A cobertura indica quais partes do código foram executadas pelos testes, mas não assegura que todos os resultados produzidos estejam de acordo com os requisitos.



---

**Projeto acadêmico — Tecnologia em Análise e Desenvolvimento de Sistemas (ADS)**

**IFPI — Instituto Federal do Piauí**