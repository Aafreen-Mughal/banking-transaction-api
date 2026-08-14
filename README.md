# Banking Transaction API

A backend banking application built with **Java and Spring Boot** that provides RESTful APIs for managing customer bank accounts. The project demonstrates a layered backend architecture using Spring Boot, Spring Data JPA, MySQL, DTOs, and Bean Validation.

## 🚀 Features

### Currently Implemented

- Create a bank account
- Retrieve all accounts
- Retrieve an account by ID
- Account request and response DTOs
- Bean Validation for incoming requests
- MySQL database integration
- Spring Data JPA / Hibernate
- RESTful API architecture
- Maven project management
- Git/GitHub version control

### Planned Features

- Update account details
- Deposit and withdrawal APIs
- Fund transfer between accounts
- `@Transactional` transaction management
- Transaction history
- Global exception handling
- `BigDecimal` for monetary calculations
- Swagger/OpenAPI documentation
- JUnit and Mockito testing
- Improved error responses

---

## 🛠️ Technologies Used

- **Java 17+**
- **Spring Boot**
- **Spring Web MVC**
- **Spring Data JPA**
- **Hibernate**
- **MySQL**
- **Bean Validation**
- **Maven**
- **Git & GitHub**

---

## 🏗️ Project Architecture

The application follows a layered architecture:

```text
Client
   |
   v
Controller
   |
   v
Service
   |
   v
Repository
   |
   v
MySQL Database
````

### Layers

**Controller**

Handles HTTP requests and responses.

**Service**

Contains the application's business logic.

**Repository**

Communicates with the database using Spring Data JPA.

**Entity**

Represents database tables.

**DTO**

Controls the data entering and leaving the API.

---

## 📁 Project Structure

```text
src/
└── main/
    ├── java/
    │   └── com/example/demo/
    │       ├── controller/
    │       ├── service/
    │       ├── repository/
    │       ├── entity/
    │       ├── dto/
    │       └── exception/
    │
    └── resources/
        └── application.properties
```

---

## 🔌 REST API Endpoints

### Create Account

```http
POST /accounts
```

Example request:

```json
{
    "accountNumber": "ACC1001",
    "customerName": "Aafreen",
    "balance": 50000
}
```

Example response:

```json
{
    "id": 1,
    "accountNumber": "ACC1001",
    "customerName": "Aafreen",
    "balance": 50000
}
```

---

### Get All Accounts

```http
GET /accounts
```

Example response:

```json
[
    {
        "id": 1,
        "accountNumber": "ACC1001",
        "customerName": "Aafreen",
        "balance": 50000
    },
    {
        "id": 2,
        "accountNumber": "ACC1002",
        "customerName": "Areeba",
        "balance": 500000
    }
]
```

---

### Get Account by ID

```http
GET /accounts/{id}
```

Example:

```http
GET /accounts/1
```

---

## ✅ Validation

Bean Validation is used to validate incoming account requests before they reach the service layer.

Example validation rules:

* Account number cannot be blank
* Customer name cannot be blank
* Balance cannot be null
* Balance cannot be negative

Example invalid request:

```json
{
    "accountNumber": "",
    "customerName": "",
    "balance": -5000
}
```

The API rejects invalid input with a `400 Bad Request`.

---

## 🗄️ Database

The application uses **MySQL** as its relational database.

Database:

```text
banking_db
```

The `Account` entity is mapped to the `account` table using JPA/Hibernate.

Example structure:

```text
account
├── id
├── account_number
├── customer_name
└── balance
```

---

## ⚙️ Running the Application

### 1. Clone the repository

```bash
git clone https://github.com/Aafreen-Mughal/banking-transaction-api.git
```

### 2. Navigate to the project

```bash
cd banking-transaction-api
```

### 3. Configure MySQL

Create the database:

```sql
CREATE DATABASE banking_db;
```

Configure your database connection in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

> Do not commit your actual database password to GitHub. Use environment variables for production environments.

### 4. Run the application

Using Maven Wrapper:

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

---

## 🧪 API Testing

The APIs can be tested using:

* Postman
* PowerShell
* curl
* Swagger/OpenAPI (planned)

Example PowerShell request:

```powershell
$body = @{
    accountNumber = "ACC1001"
    customerName = "Aafreen"
    balance = 50000
} | ConvertTo-Json

Invoke-RestMethod `
    -Uri "http://localhost:8080/accounts" `
    -Method POST `
    -ContentType "application/json" `
    -Body $body
```

---
-

---

## 👨‍💻 Author

**Aafreen Mughal**

Computer Science | Java | SQL | Spring Boot

---

