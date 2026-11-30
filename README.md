# Padrao-Singleton-Configuracao

Exemplo em Java do padrão Singleton para carregar um arquivo de configuração uma única vez e disponibilizar seus dados em memória.

## Estrutura

- `configuracao.properties`: arquivo de configuração de exemplo.
- `JogoConfig`: modelo imutável, com acesso individual aos campos e impressão de todos os valores.
- `ConfiguracaoSingleton`: cria uma única instância de forma preguiçosa e segura para uso concorrente; carrega e valida as propriedades na primeira chamada.
- `Main`: demonstra a impressão completa e a consulta de um campo individual.

## Como executar

Execute os comandos na raiz do repositório, com o JDK instalado e `javac`/`java` disponíveis no `PATH`:

```text
javac -d out src\main\java\JogoConfig.java src\main\java\ConfiguracaoSingleton.java src\main\java\Main.java
java -cp out Main
```

O arquivo `configuracao.properties` é lido relativamente ao diretório de execução. Os campos `Offline`, `AutoDLC`, `UpdateDB`, `WaitForExit` e `NoOperation` aceitam `0` ou `1`; os identificadores são numéricos. Campos textuais vazios, como `WorkingDirectory`, são permitidos.

## Roteiro reutilizável para exercícios semelhantes

Ao documentar outra solução baseada em um padrão de projeto, adapte este roteiro:

1. **Problema e objetivo:** explique o que se repete ou precisa ser centralizado e qual comportamento o enunciado exige.
2. **Padrão escolhido:** justifique por que o padrão resolve o problema sem adicionar complexidade desnecessária.
3. **Responsabilidades:** descreva cada classe, o ciclo de vida dos dados e como os clientes acessam o resultado.
4. **Execução e resultado:** informe dependências, comandos de execução e o que deve ser observado.
5. **Avaliação da resposta inicial:** indique de forma específica o que ficou incompleto, excessivo ou diferente do enunciado.
6. **Melhoria aplicada:** relacione cada ajuste ao requisito atendido, destacando simplicidade e possibilidade de acesso ou extensão.

### Modelo curto de reflexão

**O que a IA fez e por que não serviu totalmente:** [limitação, excesso, omissão ou ajuste necessário em relação ao enunciado].

**Por que meu ajuste melhorou:** [como a alteração atende melhor ao padrão pedido, aos requisitos e à simplicidade].
