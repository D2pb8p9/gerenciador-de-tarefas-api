# API de Gerenciamento de Tarefas

Este projeto é uma API RESTful para gerenciamento de tarefas, desenvolvida como atividade prática para a disciplina de Desenvolvimento Web Back end da UNINTER.

O objetivo é implementar uma API que permita o cadastro, consulta, atualização e remoção de tarefas.

## Tecnologias Utilizadas

* **Java 21**
* **Spring Boot:** Framework principal para a construção da API.
* **Spring Data JPA:** Para persistência e manipulação de dados.
* **H2 Database:** Banco de dados relacional em memória para desenvolvimento e testes.
* **Maven:** Gerenciador de dependências e build do projeto.

## Requisitos Funcionais

A API implementa os seguintes requisitos:

* [cite_start]**Criar** uma tarefa (com nome, data de entrega e responsável) [cite: 12-15].
* [cite_start]**Consultar** todas as tarefas cadastradas[cite: 16].
* [cite_start]**Consultar** uma tarefa específica pelo ID[cite: 17].
* [cite_start]**Atualizar** uma tarefa existente[cite: 18].
* [cite_start]**Remover** uma tarefa[cite: 20].

## Como Executar o Projeto

### Pré-requisitos

* JDK 21 ou superior.
* Apache Maven.
* Um cliente de API (como o Postman).

### Passos para Execução

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/D2pb8p9/gerenciador-de-tarefas-api
    cd gerenciador-de-tarefas-api
    ```

2.  **Compile e execute o projeto:**
    ```bash
    mvn spring-boot:run
    ```

3.  A API estará rodando em `http://localhost:8080`.

## Acessando o Banco de Dados (H2 Console)

Como estamos usando um banco de dados H2 em memória, você pode acessá-lo visualmente pelo seu navegador enquanto a API estiver rodando.

1.  Abra o navegador e acesse: `http://localhost:8080/h2-console`
2.  Na tela de login, verifique se o campo **JDBC URL** está como `jdbc:h2:mem:gerenciador_tarefas`.
3.  Clique em **Connect**.

## Endpoints da API

A API segue os padrões REST e expõe os seguintes endpoints:

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/tarefas` | Cria uma nova tarefa. |
| `GET` | `/tarefas` | Lista todas as tarefas. |
| `GET` | `/tarefas/{id}` | Busca uma tarefa específica pelo seu ID. |
| `PUT` | `/tarefas/{id}` | Atualiza uma tarefa existente. |
| `DELETE`| `/tarefas/{id}` | Remove uma tarefa. |

### Exemplo de Body (JSON) para `POST` e `PUT`

Lembre-se de usar o formato de data **AAAA-MM-DD**.

```json
{
  "nome": "Minha Tarefa de Teste",
  "dataEntrega": "2025-12-31",
  "responsavel": "Meu Nome - Meu RU"
}


