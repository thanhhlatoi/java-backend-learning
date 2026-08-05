CREATE DATABASE student_management;

USE student_management;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    email VARCHAR(100) UNIQUE
);

INSERT INTO students (name, age, email)
VALUES ('An', 20, 'an@example.com'),
       ('Binh', 21, 'binh@example.com');

SELECT * FROM students;
