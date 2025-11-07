# Task Manager REST API

A simple Task Manager REST API built with Spring Boot for learning and interview preparation.

## 📋 Table of Contents
- [Prerequisites](#prerequisites)
- [Project Setup](#project-setup)
- [Project Structure](#project-structure)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Testing the API](#testing-the-api)
- [Database Access](#database-access)
- [Technologies Used](#technologies-used)

## 🔧 Prerequisites

### Required Software
1. **Java Development Kit (JDK)**
   - Version: Java 17 or 21 (LTS versions)
   - Download: https://www.oracle.com/java/technologies/downloads/
   - Verify installation:
     ```bash
     java -version
     ```

2. **IDE (Choose one)**
   - **IntelliJ IDEA Community Edition** (Recommended)
     - Download: https://www.jetbrains.com/idea/download/
     - Built-in Spring Boot support
   - **VS Code** with extensions:
     - Extension Pack for Java
     - Spring Boot Extension Pack

3. **Postman** (for API testing)
   - Download: https://www.postman.com/downloads/

## 🚀 Project Setup

### Method 1: Using Spring Initializr (Web)
1. Go to https://start.spring.io/
2. Configure the project:
   - **Project:** Maven
   - **Language:** Java
   - **Spring Boot:** 3.2.x (latest stable)
   - **Project Metadata:**
     - Group: `com.niharika`
     - Artifact: `taskapi`
     - Name: `taskapi`
     - Package name: `com.niharika.taskapi`
     - Packaging: **Jar**
     - Java: **17** or **21**
3. **Add Dependencies:**
   - Spring Web
   - Spring Data JPA
   - H2 Database
   - Spring Boot DevTools
4. Click **Generate** and download the zip file
5. Extract and open in your IDE

### Method 2: Using IntelliJ IDEA
1. File → New → Project
2. Select "Spring Initializr"
3. Follow the same configuration as Method 1
4. Click Create

## 📁 Project Structure

```
taskapi/
├── src/
│   ├── main/
│   │   ├── java/com/niharika/taskapi/
│   │   │   ├── TaskapiApplication.java
│   │   │   ├── model/
│   │   │   │   └── Task.java
│   │   │   ├── repository/
│   │   │   │   └── TaskRepository.java
│   │   │   ├── service/
│   │   │   │   └── TaskService.java
│   │   │   └── controller/
│   │   │       └── TaskController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## ▶️ Running the Application

### Using Maven Wrapper (Recommended)
```bash
# On macOS/Linux
./mvnw spring-boot:run

# On Windows
mvnw.cmd spring-boot:run
```

### Using IDE
- **IntelliJ IDEA:** Right-click `TaskapiApplication.java` → Run
- **VS Code:** Click the "Run" button above the main method

### Verify It's Running
You should see output like:
```
Started TaskapiApplication in 3.456 seconds
```

The application will be available at: **http://localhost:8080**

## 🔌 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| POST | `/api/tasks` | Create new task |
| PUT | `/api/tasks/{id}` | Update task |
| DELETE | `/api/tasks/{id}` | Delete task |

### Task Object Structure
```json
{
  "id": 1,
  "title": "Task title",
  "description": "Task description",
  "completed": false
}
```

## 🧪 Testing the API

### 1. Create a Task (POST)
```bash
POST http://localhost:8080/api/tasks
Content-Type: application/json

{
  "title": "Learn Spring Boot",
  "description": "Build a REST API for interview prep",
  "completed": false
}
```

**Expected Response:** `201 Created`
```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "description": "Build a REST API for interview prep",
  "completed": false
}
```

### 2. Get All Tasks (GET)
```bash
GET http://localhost:8080/api/tasks
```

**Expected Response:** `200 OK`
```json
[
  {
    "id": 1,
    "title": "Learn Spring Boot",
    "description": "Build a REST API for interview prep",
    "completed": false
  }
]
```

### 3. Get Task by ID (GET)
```bash
GET http://localhost:8080/api/tasks/1
```

**Expected Response:** `200 OK` with task object

### 4. Update Task (PUT)
```bash
PUT http://localhost:8080/api/tasks/1
Content-Type: application/json

{
  "title": "Learn Spring Boot",
  "description": "Build a REST API for interview prep",
  "completed": true
}
```

**Expected Response:** `200 OK` with updated task

### 5. Delete Task (DELETE)
```bash
DELETE http://localhost:8080/api/tasks/1
```

**Expected Response:** `204 No Content`

### Using cURL (Command Line)
```bash
# Create a task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot","description":"Build REST API","completed":false}'

# Get all tasks
curl http://localhost:8080/api/tasks

# Get task by ID
curl http://localhost:8080/api/tasks/1

# Update task
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{"title":"Learn Spring Boot","description":"Build REST API","completed":true}'

# Delete task
curl -X DELETE http://localhost:8080/api/tasks/1
```

## 🗄️ Database Access

This project uses H2 in-memory database. To view the database:

1. Open browser: http://localhost:8080/h2-console
2. **Login credentials:**
   - JDBC URL: `jdbc:h2:mem:taskdb`
   - User Name: `sa`
   - Password: (leave empty)
3. Click "Connect"

**Note:** Data is stored in memory and will be lost when the application stops.

## 🛠️ Technologies Used

- **Spring Boot 3.2.x** - Application framework
- **Spring Web** - REST API support
- **Spring Data JPA** - Database abstraction
- **H2 Database** - In-memory database
- **Maven** - Dependency management
- **Java 17/21** - Programming language

## 📝 Key Concepts Demonstrated

- **RESTful API Design** - Standard HTTP methods and status codes
- **Layered Architecture** - Controller → Service → Repository
- **Dependency Injection** - Using `@Autowired`
- **JPA/Hibernate** - Object-Relational Mapping
- **Spring Boot Auto-configuration** - Minimal setup required

## 🎯 Next Steps

- Add input validation using `@Valid` and `@NotNull`
- Implement custom exception handling
- Add unit and integration tests
- Connect to a persistent database (PostgreSQL/MySQL)
- Add authentication with Spring Security
- Implement pagination and sorting
- Add API documentation with Swagger/OpenAPI

## 📚 Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Guides](https://spring.io/guides)
- [Baeldung Spring Tutorials](https://www.baeldung.com/spring-boot)

## 👤 Author

**Niharika**
- Project: Task Manager REST API
- Purpose: Learning Spring Boot and interview preparation

---

**Happy Coding! 🚀**
