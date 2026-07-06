API REST de Gerenciamento de Usuários
Este projeto foi desenvolvido com o objetivo de estudo e aprendizado prático sobre o desenvolvimento de APIs REST utilizando o ecossistema Spring Boot, persistência de dados em banco relacional e manipulação de requisições HTTP (CRUD).
Tecnologias Utilizadas
Java 21

Spring Boot 4.x

Spring Web (Construção dos endpoints REST)

Spring Data JPA (Camada de persistência e ORM)

MySQL (Banco de dados para armazenamento dos usuários)

Lombok (Produtividade para redução de código boilerplate)

Postman (Ferramenta utilizada para realizar os testes das rotas)

Rotas da API (Endpoints)
A API mapeia a entidade de usuários sob a rota base /user. Você pode testar os seguintes fluxos no Postman:

POST /user: Insere um novo usuário (enviar os dados do usuário no corpo da requisição em formato JSON).

GET /user: Retorna a lista de todos os usuários cadastrados no banco de dados.

PUT /user/atualizar/{id}: Atualiza os dados de um usuário existente (enviar o ID na URL e os dados atualizados no corpo da requisição).

DELETE /user/delete/{id}: Remove um usuário do banco de dados passando o ID correspondente na URL.

Configuração do Banco de Dados
A aplicação espera uma instância do MySQL rodando. Configure o seu arquivo src/main/resources/application.properties com as suas credenciais locais:

Properties
spring.datasource.url=jdbc:mysql://localhost:3306/NOME_DO_SEU_BANCO
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
spring.jpa.hibernate.ddl-auto=update
Como Executar o Projeto
Clone o repositório para sua máquina:

Bash
git clone https://github.com/SEU_USUARIO/NOME_DO_REPOSITORIO.git
Abra o projeto na sua IDE de preferência (IntelliJ IDEA, VS Code, Eclipse).

Certifique-se de ter o Java 21 configurado.

Execute a classe principal da aplicação ou utilize o comando Maven no terminal:

Bash
./mvnw spring-boot:run
Abra o Postman e aponte as requisições para http://localhost:8080/user.
