# Demo Spring Boot Application

Ye ek simple Spring Boot REST API application hai without database.

## Prerequisites
- Java 17
- Maven
- Docker (optional)

## Project Structure
```
demo-spring-boot-app/
├── src/
│   └── main/
│       ├── java/com/example/demo/
│       │   ├── DemoApplication.java
│       │   └── controller/HelloController.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── README.md
```

## Run Application (Normal Way)

### Step 1: Build the project
```bash
cd E:\demo-spring-boot-app
mvnw clean package
```

### Step 2: Run the application
```bash
java -jar target/demo-app.jar
```

Ya direct Maven se:
```bash
mvnw spring-boot:run
```

## Run Application (Docker Way)

### Step 1: Build Docker image
```bash
docker build -t demo-spring-boot-app .
```

### Step 2: Run Docker container
```bash
docker run -p 8080:8080 demo-spring-boot-app
```

## Available APIs

### 1. Simple Hello
```bash
curl http://localhost:8080/api/hello
```
Response: `Hello from Spring Boot!`

### 2. Welcome with Name
```bash
curl http://localhost:8080/api/welcome/Nasir
```
Response:
```json
{
  "message": "Welcome Nasir!",
  "status": "success"
}
```

### 3. Application Info
```bash
curl http://localhost:8080/api/info
```
Response:
```json
{
  "application": "Demo Spring Boot App",
  "version": "1.0.0",
  "java": "17.0.x",
  "os": "Windows 10"
}
```

### 4. POST Request - Greet
```bash
curl -X POST http://localhost:8080/api/greet \
  -H "Content-Type: application/json" \
  -d '{"name": "Nasir"}'
```
Response:
```json
{
  "greeting": "Namaste Nasir!",
  "timestamp": "1699123456789"
}
```

## Health Check (Actuator)
```bash
curl http://localhost:8080/actuator/health
```

## Docker Commands Reference

### Build image
```bash
docker build -t demo-spring-boot-app .
```

### Run container
```bash
docker run -p 8080:8080 --name demo-app demo-spring-boot-app
```

### Run in detached mode (background)
```bash
docker run -d -p 8080:8080 --name demo-app demo-spring-boot-app
```

### View running containers
```bash
docker ps
```

### View logs
```bash
docker logs demo-app
```

### Stop container
```bash
docker stop demo-app
```

### Remove container
```bash
docker rm demo-app
```

### Remove image
```bash
docker rmi demo-spring-boot-app
```
