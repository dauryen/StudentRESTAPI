\# StudentRESTAPI



A Student Management REST API built with Java, Spring Boot, Spring Security, JWT Authentication, and PostgreSQL.



\## Technologies Used



\- Java 17

\- Spring Boot

\- Spring Security

\- Spring Data JPA

\- PostgreSQL

\- JWT Authentication

\- Maven

\- Docker

\- JUnit 5

\- Mockito

\- MockMvc



\## Features



\- Create, Read, Update, and Delete students (CRUD)

\- DTO-based request and response handling

\- Input validation

\- Global exception handling

\- User registration and login

\- JWT Access Token and Refresh Token authentication

\- Role-based authorization

\- Unit and integration testing

\- Docker support



\## API Endpoints



| Method | Endpoint | Description |

|---|---|---|

| GET | `/students` | Get all students |

| GET | `/students/{id}` | Get student by ID |

| POST | `/students` | Create a student |

| PUT | `/students/{id}` | Update a student |

| DELETE | `/students/{id}` | Delete a student |

| GET | `/students/count` | Count students |

| POST | `/auth/register` | Register |

| POST | `/auth/login` | Login |

| POST | `/auth/refresh` | Refresh tokens |

| POST | `/auth/logout` | Logout |



\## Database



PostgreSQL is used as the database.



\## Running the Project



1\. Clone the repository.

2\. Configure your PostgreSQL database.

3\. Set the required database and JWT environment variables.

4\. Run the application:



```bash

mvn spring-boot:run

```



The application runs on:



`http://localhost:8081`



\## Author



Developed as a Java Backend learning project.

