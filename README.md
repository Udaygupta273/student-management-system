# Student Management System

A Java and SQL based application for managing student records through a simple console interface.

## Features
- Add, view, search, update and delete student records
- CRUD operations using JDBC and SQL
- MySQL database integration
- Search by student name, email or course

## Tech Stack
Java | JDBC | MySQL | SQL | Maven

## Setup
1. Install MySQL.
2. Run `database/schema.sql`.
3. Open `DBConnection.java` and replace `YOUR_MYSQL_PASSWORD` with your local MySQL password.
4. Open the project as a Maven project in IntelliJ IDEA.
5. Run `com.studentmanagement.Main`.

## Project Structure
- `Main.java` - application menu and flow
- `Student.java` - student model
- `StudentDAO.java` - CRUD and search operations
- `DBConnection.java` - database connection
- `database/schema.sql` - SQL schema


## Author

Uday Gupta
