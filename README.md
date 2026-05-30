# StudentManagementSystem (Spring Core + JDBC)

A simple menu-driven CRUD project using Spring Core (XML config), Spring JDBC, and MySQL.

## Tech Stack
- Java 17+
- Maven
- Spring Context 5.3.39
- Spring JDBC 5.3.39
- MySQL Connector/J 8.4.0

## Project Packages
- `org.sms.model` -> entity classes
- `org.sms.dao` -> JDBC data access layer
- `org.sms.service` -> service layer
- `org.sms` -> main CLI runner (`App`)

## Database Setup
Run `database.sql` in MySQL.

Database config is externalized in `src/main/resources/db.properties`:
- `db.url=jdbc:mysql://localhost:3306/studentdb`
- `db.username=root`
- `db.password=root`

Update `db.properties` with your local MySQL credentials if they differ.

## Run
```powershell
mvn clean compile
mvn exec:java -Dexec.mainClass="org.sms.App"
```

If `exec:java` is not available in your Maven setup, run from IDE by starting `org.sms.App`.

## Features
- Add student
- View student by ID
- View all students
- Update student
- Delete student

