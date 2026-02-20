# Agregador de Investimentos

API REST desenvolvida com Spring Boot para gerenciamento de usuários de um sistema agregador de investimentos.

## Tecnologias

- Java 21
- Spring Boot 3.5
- Spring Data JPA / Hibernate
- MySQL 8
- Maven

## Funcionalidades

- CRUD completo de usuários
  - Criar usuário
  - Buscar usuário por ID
  - Listar todos os usuários
  - Atualizar usuário
  - Deletar usuário

## Como executar

### Pré-requisitos

- Java 21+
- MySQL 8+
- Maven

### Configuração do banco de dados

1. Crie um banco de dados no MySQL:
```sql
CREATE DATABASE agregador_investimentos;
```

2. Copie o arquivo de configuração de exemplo:
```
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

3. Edite o `application.properties` com suas credenciais do MySQL.

### Executando

```bash
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

## Endpoints

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| POST | /v1/users | Criar usuário |
| GET | /v1/users | Listar todos os usuários |
| GET | /v1/users/{userId} | Buscar usuário por ID |
| PUT | /v1/users/{userId} | Atualizar usuário |
| DELETE | /v1/users/{userId} | Deletar usuário |

## Exemplo de requisição

### Criar usuário (POST /v1/users)
```json
{
    "username": "hayzel",
    "email": "hayzel@email.com",
    "password": "123456"
}
```
