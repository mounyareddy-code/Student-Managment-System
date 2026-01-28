CREATE DATABASE studentdb;
USE studentdb_project;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    age INT,
    course VARCHAR(50),
    marks FLOAT
);
show tables;
select * from student;
