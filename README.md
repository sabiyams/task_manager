# Task Manager

A web app to add, edit, delete and complete tasks, with a REST API and a simple web page.

## Tech stack
Java 17, Spring Boot, Spring Data JPA, Bean Validation, H2 (file mode), HTML/CSS/JavaScript, JUnit 5 and Mockito

## How to run
Needs JDK 17+ and Maven.

    mvn spring-boot:run

Open http://localhost:8080. Run tests with `mvn test`.

## API
| Method | Endpoint | Action |
|---|---|---|
| GET | /api/tasks | List tasks |
| POST | /api/tasks | Add a task |
| PUT | /api/tasks/{id} | Edit a task |
| PATCH | /api/tasks/{id}/complete?value=true | Mark complete or incomplete |
| DELETE | /api/tasks/{id} | Delete a task |
