Student Management System - README
---------------------------------
This is a simple Java + JDBC + MySQL Student Management System.

Requirements:
- Java JDK 8 or above
- MySQL server running locally
- MySQL Connector/J (JDBC driver) - e.g., mysql-connector-java-8.0.xx.jar
- Optional: An IDE like IntelliJ IDEA, Eclipse, or VS Code with Java support

Database credentials used in project:
- Host: localhost
- Port: 3306
- Database: student_db
- Username: root
- Password: 7057

Setup steps:
1. Import database:
   - Run `database.sql` in your MySQL client (MySQL Workbench / CLI):
     mysql -u root -p7057 < database.sql
2. Add MySQL Connector/J to your project's classpath.
   - If using an IDE, add the connector jar to project libraries.
   - If running from command line, include the jar in the -cp when compiling/running.
3. Compile & Run from IDE:
   - Open the `src` folder as a project in your IDE.
   - Ensure the MySQL connector jar is added to project dependencies.
   - Run the `ui.MainApp` class.
4. Compile & Run from command line (example):
   - javac -cp "path/to/mysql-connector-java-8.0.xx.jar" -d out src/db/DBConnection.java src/model/Student.java src/dao/StudentDAO.java src/ui/MainApp.java
   - java -cp "out:path/to/mysql-connector-java-8.0.xx.jar" ui.MainApp

Notes:
- Update DBConnection.java if your MySQL host/port/user/password are different.
- The web folder contains a simple static frontend template if you want to extend the app to a web-based UI later.
