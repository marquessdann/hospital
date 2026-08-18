# Hospital API

API REST de gestão hospitalar com Spring Boot, JPA e Swagger.

## Stack

- Java 17
- Spring Boot 3.3
- Spring Data JPA
- H2 Database (em memória)
- springdoc-openapi (Swagger UI)

## Entidades

- Paciente
- Medico
- Consulta (relaciona Paciente e Medico)

## Como rodar

```bash
mvn spring-boot:run
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- H2 Console: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:hospitaldb`, user `sa`, sem senha)

## Endpoints

- `GET/POST /api/pacientes`, `GET/PUT/DELETE /api/pacientes/{id}`
- `GET/POST /api/medicos`, `GET/PUT/DELETE /api/medicos/{id}`
- `GET/POST /api/consultas`, `GET/DELETE /api/consultas/{id}`, `PUT /api/consultas/{id}/status`

## Rodando com Docker

```bash
docker build -t hospital-api .
docker run -p 8080:8080 hospital-api
```

## Testes

```bash
mvn test
```

## CI

O projeto tem um workflow do GitHub Actions que compila e empacota a aplicação a cada push, garantindo que o build está sempre íntegro.
