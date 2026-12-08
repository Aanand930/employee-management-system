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
├── service
│   ├── EmployeeService.java
│   └── EmployeeServiceImpl.java
│
├── repository
│   └── EmployeeRepository.java
│
├── entity
│   └── Employee.java
│
├── exception
│   ├── ResourceNotFoundException.java
│   └── GlobalExceptionHandler.java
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
Create Employee
POST /api/employees
Get All Employees
GET /api/employees
Get Employee By ID
GET /api/employees/{id}
Update Employee
PUT /api/employees/{id}
Delete Employee
DELETE /api/employees/{id}
Search Employee By Name
GET /api/employees/search/{name}
Get Employees By Department
GET /api/employees/department/{department}
📮 Sample Request
{
  "firstName": "Aanand",
  "lastName": "Sahu",
  "email": "aanand@gmail.com",
  "department": "IT",
  "salary": 50000
}
▶️ How to Run
git clone https://github.com/Aanand930/employee-management-system.git

cd employee-management-system

./mvnw spring-boot:run
✅ Learning Outcomes
REST API Development
Spring Boot Architecture
Spring Data JPA & Hibernate
MySQL Integration
Exception Handling
Validation
Git & GitHub Version Control
👨‍💻 Author
Aanand Sahu

GitHub: https://github.com/Aanand930
LinkedIn: https://www.linkedin.com/in/aanand-sahu-3b781b26b/
