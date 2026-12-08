Employee Management System
A backend Employee Management System developed using Spring Boot and MySQL to manage employee records through RESTful APIs.

🚀 Features
Add Employee
Get All Employees
Get Employee By ID
Update Employee Details
Delete Employee
Search Employee by Name
Filter Employees by Department
Input Validation
Global Exception Handling
🛠️ Tech Stack
Java 21
Spring Boot 3
Spring Data JPA
Hibernate
MySQL
Maven
Lombok
Postman
Git & GitHub
📁 Project Structure
src/main/java/com/example
│
├── controller
│   └── EmployeeController.java
│
├── entity
│   └── Employee.java
│
├── repository
│   └── EmployeeRepository.java
│
├── service
│   ├── EmployeeService.java
│   └── EmployeeServiceImpl.java
│
├── exception
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
│
└── EmployeeManagementSystemApplication.java
⚙️ Database Configuration
Create a MySQL database:

CREATE DATABASE ems_db;
Configure application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/ems_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
📌 API Endpoints
Method	Endpoint	Description
POST	/api/employees	Create Employee
GET	/api/employees	Get All Employees
GET	/api/employees/{id}	Get Employee By ID
PUT	/api/employees/{id}	Update Employee
DELETE	/api/employees/{id}	Delete Employee
GET	/api/employees/search/{name}	Search Employee By Name
GET	/api/employees/department/{department}	Get Employees By Department
📮 Sample Request
{
  "firstName": "Aanand",
  "lastName": "Sahu",
  "email": "aanand@gmail.com",
  "department": "IT",
  "salary": 50000
}
▶️ Running the Project
Clone Repository
git clone https://github.com/Aanand930/employee-management-system.git
Navigate to Project Directory
cd employee-management-system
Run Application
./mvnw spring-boot:run
Application will start on:

http://localhost:8080
✅ Learning Outcomes
REST API Development using Spring Boot
Database Integration with MySQL
ORM using Hibernate & Spring Data JPA
CRUD Operations
Validation & Exception Handling
Layered Architecture (Controller-Service-Repository)
Git & GitHub Version Control
👨‍💻 Author
Aanand Sahu

GitHub: https://github.com/Aanand930
LinkedIn: https://www.linkedin.com/in/aanand-sahu-3b781b26b/
