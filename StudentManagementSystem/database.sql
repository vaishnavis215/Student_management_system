CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100),
    course VARCHAR(50),
    age INT
);

-- Sample data
INSERT INTO students(name, email, course, age) VALUES
('Amit Sharma', 'amit@example.com', 'BCA', 20),
('Sneha Patil', 'sneha@example.com', 'BSc CS', 21);
