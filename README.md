# Cadastro de Pessoas com JDBC

Projeto de estudo em Java que demonstra conexão com banco de dados via JDBC, aplicando o padrão DAO (Data Access Object) e boas práticas de gerenciamento de recursos com `try-with-resources`.

## Sobre o projeto

O sistema conecta a um banco de dados H2 embarcado, garante a criação da tabela `pessoa` (se ainda não existir) e popula alguns registros iniciais usando `MERGE` (evitando duplicidade em execuções repetidas). Em seguida, consulta os dados e gera um arquivo de texto (`pessoas.txt`) com as informações formatadas.

## Tecnologias

- Java
- JDBC
- H2 Database (banco embarcado, arquivo local)
- SQL

## Estrutura

```
src/
├── Database.java        # Responsável pela conexão e inicialização do banco
├── Pessoa.java           # Modelo de dados + consulta (SELECT) via JDBC
└── PessoaGenerate.java   # Ponto de entrada: extrai os dados e gera o arquivo de saída
```

## Conceitos aplicados

- **Separação de responsabilidades**: cada classe tem uma função clara — conexão (`Database`), modelo/consulta (`Pessoa`) e geração de relatório (`PessoaGenerate`).
- **try-with-resources**: `Connection`, `Statement` e `ResultSet` são fechados automaticamente, evitando vazamento de recursos.
- **MERGE vs INSERT**: uso de `MERGE INTO ... KEY(id)` para inserir ou atualizar registros sem gerar erro de chave duplicada em execuções repetidas.
- **Mapeamento de ResultSet**: conversão dos dados retornados pelo banco em objetos `Pessoa`.

## Como executar

> Projeto desenvolvido e testado em compilador online (OneCompiler), por isso não há estrutura de build (Maven/Gradle) nem `package`.

1. Compile as três classes (`Database.java`, `Pessoa.java`, `PessoaGenerate.java`) no mesmo diretório.
2. Certifique-se de ter o driver JDBC do H2 disponível no classpath.
3. Execute `PessoaGenerate`.
4. O arquivo `pessoas.txt` será gerado com os registros da tabela `pessoa`.

## Possíveis melhorias futuras

- Adicionar operações de INSERT/UPDATE/DELETE explícitas (CRUD completo)
- Externalizar configurações de conexão (usuário, senha, URL do banco)
- Adicionar testes unitários
