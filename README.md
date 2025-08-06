# 🌆 City Service

City Service is a Spring Boot microservice that provides CRUD operations for city-related data. It's a part of the full microservices architecture.

## 🚀 Features
- Spring Boot 3.5.4
- JWT-based Authentication
- PostgreSQL + Liquibase
- Service Discovery via Eureka
- API Gateway compatible
- Docker & Docker Compose support
- Swagger/OpenAPI docs
- Micrometer + Zipkin for tracing

## 🧱 Tech Stack
- Java 17
- Spring Boot, Spring Data JPA, Spring Security
- PostgreSQL, Liquibase
- Micrometer, Zipkin, Eureka Client, Feign
- OpenAPI (Swagger)

## 📦 API Endpoints
- `GET /api/cities`
- `GET /api/cities/{id}`
- `POST /api/cities`
- `DELETE /api/cities/{id}`

## 🐳 Docker Instructions
```bash
docker-compose up --build
```

## 🔐 Security
JWT token required for all endpoints except `/actuator/**`
Pass token as:
```http
Authorization: Bearer <token>
```

## 🔍 Swagger UI
Access via: [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html)

## 🔗 Feign Client
Preconfigured `UserClient` to call `user-service`.

## 📁 Profile Configs
See `application.yml` for `dev` and `prod` configs.