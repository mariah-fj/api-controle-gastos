# Controle de Gastos

API REST para registrar despesas pessoais, feita com Java 21, Spring Boot, Spring Data JPA e H2.

## Como rodar

No Windows: `.\mvnw.cmd spring-boot:run`

No Linux/Mac: `./mvnw spring-boot:run`

## Rotas

| Método | Rota | Ação |
|---|---|---|
| GET | /despesas | Lista as despesas |
| POST | /despesas | Cadastra uma despesa |
| PUT | /despesas/{id} | Edita uma despesa |
| DELETE | /despesas/{id} | Apaga uma despesa |

## Exemplo de corpo (POST e PUT)

{"descricao":"Mercado","valor":150.50,"categoria":"Alimentacao","data":"2026-12-17"}