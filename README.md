# Task Manager CRUD Application

## Cognifyz Technologies Internship - Level 2 Task 3

### Project Overview

The Task Manager CRUD Application is a console-based Java project that uses JDBC to connect with a MySQL database. The application allows users to perform Create, Read, Update, and Delete (CRUD) operations on tasks through a menu-driven interface.

### Objective

To implement CRUD functionality using Java and MySQL while demonstrating database connectivity, SQL query execution, and object-oriented programming concepts.

### Features

* Create new tasks
* View all tasks
* Update existing tasks
* Delete tasks
* MySQL database integration using JDBC
* Menu-driven console interface
* Persistent data storage

### Technologies Used

* Java
* JDBC (Java Database Connectivity)
* MySQL
* SQL
* VS Code / Eclipse

### Database Schema

#### Database

```sql
CREATE DATABASE taskdb;
```

#### Table

```sql
CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    task_name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    status VARCHAR(20)
);
```

### ER Diagram

```text
+----------------+
|     TASKS      |
+----------------+
| id (PK)        |
| task_name      |
| description    |
| status         |
+----------------+
```

### Project Structure

```text
TaskManagerCRUD/
│
├── TaskManagerMySQL.java
├── database.sql
├── mysql-connector-j.jar
└── README.md
```

### How to Run

1. Install MySQL Server.
2. Create the database and table using the provided SQL script.
3. Download MySQL Connector/J and add it to your project.
4. Update database credentials in the Java code.
5. Compile and run the application.

Compile:

```bash
javac TaskManagerMySQL.java
```

Run:

```bash
java TaskManagerMySQL
```

### Sample Operations

* Add a new task
* Display all tasks
* Update task details
* Delete completed tasks

### Learning Outcomes

* Java JDBC Connectivity
* CRUD Operations
* MySQL Database Management
* SQL Queries
* Object-Oriented Programming
* Console Application Development

### Internship Details

Organization: Cognifyz Technologies

Level: Intermediate (Level 2)

Task: Task 3 - Create a Console Application for Basic CRUD Operations on a List of Tasks

### Author

Amuthasuriyan J

### Tagline

Where Data Meets Intelligence 🚀
