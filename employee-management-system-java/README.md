# Employee Management System (Java + MySQL, Console)

A simple **console-based Employee Management System** built using **Java, JDBC, and MySQL**.
This project is designed for beginners and freshers applying for **Software Developer** roles.

## Features

- Add new employee
- View all employees
- Update existing employee
- Delete employee
- Simple menu-driven console UI
- Uses JDBC to connect to MySQL database

## Tech Stack

- Java 8+
- MySQL
- JDBC
- IDE: VS Code / IntelliJ / Eclipse

---

## 1. Database Setup (MySQL)

Run the following SQL commands in MySQL to create the database and table.

```sql
CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    salary DOUBLE NOT NULL,
    department VARCHAR(100) NOT NULL
);
```

---

## 2. Project Structure

```text
employee-management-system-java/
├── README.md
├── schema.sql
└── src
    ├── Employee.java
    ├── EmployeeDAO.java
    ├── DBConnection.java
    └── Main.java
```

---

## 3. Configure Database Connection

Open `DBConnection.java` and update these values based on your MySQL setup:

```java
private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
private static final String USER = "root";        // replace with your MySQL username
private static final String PASSWORD = "root";    // replace with your MySQL password
```

---

## 4. Compile & Run

### Using Command Line

```bash
cd employee-management-system-java/src

# Compile
javac *.java

# Run
java Main
```

Make sure the MySQL JDBC driver (for example, `mysql-connector-j.jar`) is added to your classpath.

### Using an IDE (IntelliJ / Eclipse / VS Code)

- Create a new Java project
- Copy the `src` files into `src` folder of your project
- Add MySQL JDBC driver to project libraries
- Run `Main` class

---

## 5. How to Describe This Project in Your Resume

**Employee Management System – Java, MySQL, JDBC**  
- Developed a console-based CRUD application to manage employee records using Java and MySQL.  
- Implemented JDBC-based data access layer for adding, updating, viewing, and deleting employees.  
- Followed modular design with separate classes for entities, database connection, and data access logic.
```
