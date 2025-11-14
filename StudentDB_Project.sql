CREATE DATABASE StudentDB_Project;
USE StudentDB_Project;

CREATE TABLE students (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(50),
  age INT,
  course VARCHAR(50),
  marks FLOAT
);

INSERT INTO students (name, age, course, marks) VALUES
  ("Rohit Sharma", 20, "Computer Science", 85.5),
  ("Anjali Singh", 19, "Data Science", 92.0),
  ("Kiran Kumar", 21, "Mechanical Engineering", 76.4),
  ("Mounya", 20, "CSE", 95.0),
  ("Harsha", 22, "Electronics", 88.3);