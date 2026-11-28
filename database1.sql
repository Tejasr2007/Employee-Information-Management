CREATE DATABASE employee_db;

USE employee_db;

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(100),
    designation VARCHAR(50),
    salary DOUBLE,
    department VARCHAR(50)
);