# API REST - Gerenciamento de Usuários

API REST desenvolvida com Java 21, Spring Boot 4.0.6, Spring Data JPA e MySQL para gerenciamento de usuários.

O projeto implementa um CRUD (Create, Read, Update e Delete) utilizando arquitetura em camadas, permitindo o cadastro, consulta, atualização e remoção de usuários por meio de requisições HTTP.

---

Objetivo

Este projeto foi desenvolvido para estudar colocando em prática conceitos fundamentais do desenvolvimento backend com Spring Boot, incluindo:

- Desenvolvimento de APIs REST;
- Arquitetura em camadas;
- Persistência de dados utilizando Spring Data JPA;
- Integração com banco de dados MySQL;
- Operações CRUD;
- Manipulação de requisições HTTP.

Tecnologias Utilizadas

- Java 21
- Spring Boot 4.0.6
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Lombok
- Maven
- Postman


# Estrutura do Projeto

src
└── main
    ├── java
    │   └── teste.demo
    │       ├── Controller
    │       ├── Service
    │       ├── Repository
    │       ├── domain
    │       └── DemoApplication.java
    └── resources
        └── application.properties


Organização das Camadas

### Controller

Recebe as requisições HTTP e retorna as respostas da API.

### Service

Contém a lógica de negócio da aplicação e faz a comunicação entre Controller e Repository.

### Repository

Responsável pela comunicação com o banco de dados utilizando Spring Data JPA.

### Domain

Representa a entidade persistida no banco de dados.

---

Funcionalidades

- Cadastro de usuários
- Listagem de usuários cadastrados
- Atualização de usuários
- Remoção de usuários

---

Modelo da Entidade

| Campo | Tipo |
|--------|------|
| id | Integer |
| name | String |
| email | String |

---

# Endpoints

| Método | Endpoint | Descrição |
|---------|----------|-----------|
| POST | `/user` | Cadastra um novo usuário |
| GET | `/user` | Lista todos os usuários |
| PUT | `/user/atualizar/{id}` | Atualiza um usuário existente |
| DELETE | `/user/delete/{id}` | Remove um usuário |

> Os endpoints acima representam exatamente a implementação atual da aplicação.

---

# Exemplo de Requisição

## POST `/user`

```json
{
    "name": "João Silva",
    "email": "joao@email.com"
}
```

---

# Configuração do Banco de Dados

Configure o arquivo:

```
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/teste
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
```

> O projeto utiliza o banco de dados teste e a tabela user.

---

# Como Executar o Projeto

## 1. Clone o repositório

```bash
git clone https://github.com/Cauapassos/api-rest.git
```

## 2. Entre na pasta do projeto

```bash
cd api-rest
```

## 3. Configure o banco MySQL

Crie o banco de dados chamado teste e configure as credenciais no arquivo `application.properties`.

## 4. Execute a aplicação

Utilizando o Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Ou execute a classe DemoApplication pela sua IDE.

---

# Testando a API

A API pode ser testada utilizando:

- Postman
- Insomnia
- Thunder Client

URL base:

```
http://localhost:8080/user
```

---

# Melhorias Futuras

- Implementar validação dos dados utilizando Bean Validation.
- Padronizar os endpoints seguindo as convenções REST.
- Adicionar tratamento global de exceções.
- Implementar DTOs.
- Documentar a API com Swagger/OpenAPI.
- Adicionar testes unitários e de integração.
- Implementar autenticação utilizando Spring Security e JWT.

---

# Licença

Projeto desenvolvido exclusivamente para fins de estudo e prática de desenvolvimento backend utilizando Spring Boot.
