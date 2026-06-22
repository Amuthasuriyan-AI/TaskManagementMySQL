CREATE DATABASE taskdb;

USE taskdb;

CREATE TABLE tasks (
    id INT PRIMARY KEY AUTO_INCREMENT,
    task_name VARCHAR(100) NOT NULL,
    status VARCHAR(20) NOT NULL
);
USE taskdb;

SHOW TABLES;