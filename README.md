# EventosTec API — Spring Boot + AWS

[![CI](https://github.com/CarlosDRRocha/API-SPRING-AWS/actions/workflows/ci.yml/badge.svg)](https://github.com/CarlosDRRocha/API-SPRING-AWS/actions/workflows/ci.yml)

REST API for event management built with **Java 21** and **Spring Boot 3.3**:
events with image upload to **Amazon S3**, discount coupons, PostgreSQL with
**Flyway** migrations, MapStruct DTO mapping, validation, and unit tests
(JUnit 5 + Mockito, JaCoCo coverage).

## Endpoints

| Method | Path | Description |
|---|---|---|
| `POST` | `/api/event` | Create event (multipart, with image upload to S3) |
| `GET` | `/api/event` | List events |
| `GET` | `/api/event/{eventId}` | Get event by id |
| `GET` | `/api/event/filter` | Filter events |
| `GET` | `/api/event/search` | Search events |
| `POST` | `/api/coupon/event/{eventId}` | Create coupon for an event |

Interactive documentation: `/swagger-ui.html` (spec at `/v3/api-docs`).
Disable in production with `SPRINGDOC_ENABLED=false`.

## Running locally

Prerequisites: Java 21, Docker (for PostgreSQL).

```bash
cd api
docker compose up -d          # PostgreSQL (set DB_PASS in your environment)
export DB_URL=jdbc:postgresql://localhost:5432/eventostec
export DB_USER=admin
export DB_PASS=<your-local-password>
export AWS_ACCESS_KEY=...     # only needed for S3 image upload
export AWS_SECRET_KEY=...
./mvnw spring-boot:run        # http://localhost:8080
./mvnw verify                 # tests + coverage
```

Credentials are read from environment variables only — nothing secret is
committed to this repository.

## Stack

Java 21 · Spring Boot 3.3 · Spring Data JPA · PostgreSQL · Flyway ·
AWS SDK (S3) · MapStruct · Lombok · Docker · JUnit 5 · Mockito

## Author

Carlos Daniel Ribeiro Rocha — [GitHub](https://github.com/CarlosDRRocha) ·
[LinkedIn](https://www.linkedin.com/in/carlos-daniel-ribeiro-rocha-3a3791255/)
