# Secure JWT Authentication Microservice

A lightweight microservice-based authentication system built with **Spring Boot**, **Spring Security**, **JWT**, and **Docker Compose**.

This project demonstrates:

* JWT authentication and authorization
* Secure API design
* Java microservices architecture
* Docker containerization
* Environment-based secret management
* Basic API protection patterns used in enterprise systems

---

# Architecture

The system consists of two Spring Boot microservices:

## 1. Auth Service

Responsible for:

* Authenticating users
* Issuing JWT access tokens
* (Optional) Refreshing expired tokens

### Endpoint

```http
POST /auth/login
```

Example request:

```json
{
  "username": "admin",
  "password": "password"
}
```

Example response:

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

## 2. Resource Service

Responsible for:

* Validating JWT tokens
* Serving protected resources

### Endpoint

```http
GET /api/data
```

Requires:

```http
Authorization: Bearer <token>
```

Example response:

```json
{
  "message": "Protected resource accessed successfully"
}
```

---

# Tech Stack

| Technology      | Purpose                        |
| --------------- | ------------------------------ |
| Java 17         | Backend language               |
| Spring Boot     | Microservice framework         |
| Spring Security | Authentication & authorization |
| JJWT            | JWT creation/validation        |
| Maven           | Dependency management          |
| Docker          | Containerization               |
| Docker Compose  | Multi-container orchestration  |
| JUnit           | Unit testing                   |
| Swagger/OpenAPI | API documentation              |

---

# Project Structure

```text
secure-jwt-microservice/
│
├── auth-service/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── resource-service/
│   ├── src/
│   ├── Dockerfile
│   └── pom.xml
│
├── docker-compose.yml
└── README.md
```

---

# Security Features

* JWT-based stateless authentication
* Token expiration handling
* Request filtering with Spring Security
* Shared secret injected via environment variables
* Rejection of invalid or tampered tokens
* No hardcoded credentials or secrets in source code

---

# Running the Project

## Prerequisites

Install:

* Java 17+
* Maven 3.9+
* Docker Desktop

---

# Clone the Repository

```bash
git clone <your-repo-url>
cd secure-jwt-microservice
```

---

# Configure Environment Variables

Create a `.env` file in the root directory:

```env
JWT_SECRET=mySuperSecureJwtSecretKey12345
```

---

# Start the Services

```bash
docker compose up --build
```

Services:

| Service          | Port |
| ---------------- | ---- |
| Auth Service     | 8081 |
| Resource Service | 8082 |

---

# Example Workflow

## 1. Login

```bash
curl -X POST http://localhost:8081/auth/login \
-H "Content-Type: application/json" \
-d '{"username":"admin","password":"password"}'
```

Response:

```json
{
  "token":"<JWT_TOKEN>"
}
```

---

## 2. Access Protected Resource

```bash
curl http://localhost:8082/api/data \
-H "Authorization: Bearer <JWT_TOKEN>"
```

---

# Docker Overview

Each service uses a multi-stage Docker build:

1. Build stage using Maven
2. Lightweight runtime stage using Eclipse Temurin JRE

Example runtime image:

```dockerfile
FROM eclipse-temurin:17-jre
```

Docker Compose provides:

* Shared networking
* Environment variable injection
* Multi-container orchestration

---

# API Documentation

Swagger/OpenAPI documentation can be added for:

* `/auth/login`
* `/auth/refresh`
* `/api/data`

Example:

```yaml
openapi: 3.0.0
info:
  title: Secure JWT Auth API
  version: 1.0.0
```

---

# Testing

Run unit tests:

```bash
mvn test
```

Suggested test coverage:

* JWT generation
* Token validation
* Authentication failure cases
* Protected endpoint access

---

# Future Improvements

Potential enhancements:

* Refresh token support
* Role-based authorization
* Database-backed users
* API Gateway integration
* HTTPS/TLS support
* OAuth2/OpenID Connect
* Kubernetes deployment
* CI/CD pipeline with GitHub Actions

---

# Design Decisions

## Why JWT?

JWT provides:

* Stateless authentication
* Scalability for distributed systems
* Secure service-to-service communication
* Reduced server-side session management

## Why Microservices?

Separating authentication from resource access improves:

* Security isolation
* Scalability
* Maintainability
* Independent deployment

## Why Environment Variables?

Secrets should never be hardcoded in source control. Using environment variables aligns with enterprise security best practices.

---

# Learning Goals

This project was built to practice:

* Enterprise Java development
* Spring Security fundamentals
* Secure API architecture
* Docker workflows
* Microservice communication
* Debugging distributed systems
