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

## Prompts para pedir orientação sem receber a solução

Se o objetivo é aprender e desenvolver a resposta por conta própria, formule o pedido como uma solicitação de orientação. Diga explicitamente para a IA não escrever o programa, não entregar a resposta final e não alterar os arquivos.

### Prompt inicial

> Quero resolver este exercício por conta própria. Não escreva código, não forneça a solução pronta e não altere meus arquivos. Ajude-me a entender o enunciado: quais são os requisitos, quais conceitos devo estudar e que decisões preciso tomar? Faça perguntas orientadoras e dê apenas uma próxima pista por vez. Espere minha tentativa antes de avançar.

### Prompt para avançar uma etapa

> Considerando o que já tentei e o requisito [descreva o requisito], indique somente o próximo passo que devo investigar. Não implemente nem escreva a resposta por mim. Explique como posso verificar se minha própria tentativa está correta e espere meu retorno.

### Prompt para revisar uma tentativa

> Compare minha tentativa com os requisitos do enunciado. Não reescreva o código nem apresente uma solução completa. Aponte primeiro o requisito que ainda não atendi, explique o problema com uma pista e sugira um teste ou pergunta que me ajude a corrigi-lo.

Remova ou adapte esses limites somente se quiser que a IA passe de tutora a implementadora.

## Histórico de commits como documentação

O histórico do repositório deve contar, em ordem, como a solução evoluiu. Antes de finalizar, pergunte: **“Quem lê o histórico de commits consegue entender as etapas e as decisões da solução?”** Se não, reorganize as alterações e esclareça as mensagens.

- Faça um commit em português para cada etapa de implementação sugerida e realizada; não registre etapas ainda não implementadas.
- Mantenha cada commit curto e agrupe apenas ajustes correlatos da mesma etapa.
- Escreva uma mensagem que resuma o conjunto de alterações e revele a progressão da solução, sem tentar colocar todo o detalhamento no título.
- Use comentários de linha no GitHub para explicar decisões pontuais e comentários no código apenas quando ajudarem a entender uma escolha não óbvia.
- Revise a sequência completa de mensagens como uma narrativa: cada passo deve fazer sentido em relação ao anterior e ao problema.

Exemplo de sequência para este exercício:

1. `Adiciona modelo de configuracao do jogo`
2. `Carrega configuracoes do jogo com Singleton`
3. `Adiciona ponto de entrada para demonstracao`
4. `Documenta o padrao e o modelo de resposta`
