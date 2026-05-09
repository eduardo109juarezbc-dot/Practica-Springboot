# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
mvnw.cmd clean package

# Run
mvnw.cmd spring-boot:run

# Test (all)
mvnw.cmd test

# Test (single class)
mvnw.cmd test -Dtest=PracticaApplicationTests
```

## Tech Stack

- **Java 21** with **Spring Boot 4.0.6**
- **Spring Web MVC** for REST endpoints
- **Spring Data JPA** for data access
- **MySQL** as the database (runtime driver included)
- **Maven** (wrapper at `mvnw.cmd`) for build

## Architecture

This is a fresh Spring Boot starter. The expected layered architecture is:

```
Controller (REST) → Service → Repository (JPA) → MySQL
```

Source lives under `src/main/java/com/example/practica/`. The application entry point is `PracticaApplication.java` (`@SpringBootApplication`). Application configuration goes in `src/main/resources/application.yaml` (currently only sets `spring.application.name`).

Database connection properties (URL, credentials) must be added to `application.yaml` before JPA entities will work.
