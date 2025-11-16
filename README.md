# Base Payments Registry

A Spring Cloud Netflix Eureka Server for service discovery in the EAD (Ensino à Distância) payments microservices ecosystem.

## Description

This application serves as a service registry for the EAD payments microservices architecture. It allows services to find and communicate with each other without hardcoding hostname and port information. Services register with the Eureka Server and the Eureka Server knows all client applications running on each port and IP address.

## Technologies

- Java 21
- Spring Boot 3.3.5
- Spring Cloud Netflix Eureka Server
- Gradle

## Prerequisites

- JDK 21
- Gradle

## Configuration

The application is configured to run on port 8761 (the default port for Eureka Server). Key configuration settings in `application.yml` include:

```yaml
spring:
  application:
    name: base-payments-registry
  cache:
    type: redis
    redis:
      time-to-live: 30s
  data:
    redis:
      host: localhost
      port: 6379
      timeout: 5s

server:
  port: 8761

eureka:
  client:
    register-with-eureka: false
    fetch-registry: false
  instance:
    prefer-ip-address: false
```

## Building and Running

### Using Gradle

```bash
./gradlew build
./gradlew bootRun
```

### Using Java

```bash
./gradlew build
java -jar build/libs/base-payments-registry-0.0.1-SNAPSHOT.jar
```

## Testing

The integration tests expect Redis to be available (for example via `docker compose up -d redis`). Once Redis is running locally you can execute:

```bash
./gradlew test
```

## Usage

Once the application is running, you can access the Eureka dashboard at:

```
http://localhost:8761
```

The dashboard provides information about registered services, their status, and other details.

## Redis-backed Cache

Spring Cloud LoadBalancer now uses Redis as the backing cache. A ready-to-run single-node Redis instance is provided via `compose.yaml`.

### Start Redis locally

```bash
docker compose up -d redis
```

This launches a lightweight Redis container that exposes port `6379`. Adjust `REDIS_HOST`, `REDIS_PORT`, or `REDIS_PASSWORD` environment variables if you want to point to a different Redis deployment or secure it.

Stop Redis with:

```bash
docker compose down
```

## Registering Services with Eureka

To register a service with this Eureka Server, add the following dependencies and configuration to your client application:

```gradle
dependencies {
    implementation 'org.springframework.cloud:spring-cloud-starter-netflix-eureka-client'
}
```

```yaml
eureka:
  client:
    serviceUrl:
      defaultZone: http://localhost:8761/eureka/
```

## Monitoring

The application exposes all Spring Boot Actuator endpoints for monitoring:

```yaml
management:
  endpoints:
    web:
      exposure:
        include: "*"
```

You can access these endpoints at:

```
http://localhost:8761/actuator
```

## License

[Add your license information here]

## Contact

[Add your contact information here]
