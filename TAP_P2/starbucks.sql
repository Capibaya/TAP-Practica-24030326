CREATE DATABASE IF NOT EXISTS starbucks;
USE starbucks;
CREATE TABLE IF NOT EXISTS pedidos(
        id INT AUTO_INCREMENT PRIMARY KEY,
        cliente VARCHAR(40),
        producto VARCHAR(40),
        cantidad INT,
        precio DOUBLE
);