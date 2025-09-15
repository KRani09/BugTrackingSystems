CREATE DATABASE bugtracker;
USE bugtracker;
CREATE TABLE bugs (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    description TEXT,
    priority VARCHAR(10),
    status VARCHAR(20)
);
