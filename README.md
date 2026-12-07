# Demo DAO JDBC

Projeto de estudo em Java demonstrando acesso a banco de dados MySQL via JDBC com o padrão DAO (Data Access Object), com operações CRUD.

## Tecnologias

- Java
- JDBC
- MySQL

## Pré-requisitos

- JDK instalado
- MySQL rodando localmente

## Configuração do banco

1. Crie um banco de dados MySQL local (este repositório não inclui script SQL de criação das tabelas).
2. Copie o arquivo `db.properties.example` para `db.properties` na raiz do projeto.
3. Preencha `user`, `password` e `dburl` no `db.properties` com os dados do seu banco local.

> O `db.properties` está no `.gitignore` e não deve ser versionado, pois contém credenciais locais. Versione apenas o `db.properties.example`, com valores de exemplo.

## Como executar

Abra o projeto no IntelliJ IDEA e execute as classes de demonstração existentes em `src/application` (`Program` e `Program2`).






