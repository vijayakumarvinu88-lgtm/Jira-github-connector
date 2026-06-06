# Spring AI Demo

A Spring Boot starter project with:

- Spring Boot 3.4.0
- Spring Data JPA
- Spring Security
- Spring AI starter dependency
- In-memory H2 database

## Run

With Gradle installed:
```powershell
gradle bootRun
```

Once Gradle is available, you can generate the wrapper with:
```powershell
gradle wrapper
```

## Endpoints

- `GET /api/hello`
- `GET /api/customers`
- `POST /api/ai?prompt=hello`

## Authentication

Use HTTP Basic with:

- username: `user`
- password: `password`
