Employee Management System (Java + MySQL + JDBC)

A simple console-based Employee Management System built using Java, JDBC, and MySQL.
This project demonstrates CRUD operations, modular programming, and database connectivity — perfect for beginners and freshers applying for Software Developer roles.

🚀 Features

✔ Add new employees
✔ View all employees
✔ Update employee details
✔ Delete employees
✔ JDBC-based database interaction
✔ Clean, menu-driven console interface
✔ Follows modular OOP structure

🛠 Tech Stack
Component	Technology
Language	Java (Core Java, OOP)
Database	MySQL
Connectivity	JDBC
Tools	VS Code / IntelliJ / Eclipse
Build	javac / Java CLI
🗄 Database Setup (MySQL)

Run the following SQL commands:

CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    salary DOUBLE NOT NULL,
    department VARCHAR(100) NOT NULL
);

📁 Project Structure
employee-management-system-java/
│
├── README.md
├── schema.sql
└── src/
    ├── Employee.java
    ├── EmployeeDAO.java
    ├── DBConnection.java
    └── Main.java

⚙ Configure Database Connection

Open DBConnection.java and update:

private static final String URL = "jdbc:mysql://localhost:3306/employee_db";
private static final String USER = "root";      // your MySQL username
private static final String PASSWORD = "root";  // your MySQL password

▶ How to Run the Project
1. Using Command Line
cd src

# Compile all files
javac *.java

# Run program
java Main


Make sure the MySQL JDBC driver (mysql-connector-j.jar) is added to your classpath.

2. Using an IDE

Create a new Java project

Copy the src folder files

Add MySQL JDBC connector jar to project libraries

Run the Main class

📝 Output Example
===== Employee Management System =====
1. Add Employee
2. View All Employees
3. Update Employee
4. Delete Employee
5. Exit
Enter your choice:
