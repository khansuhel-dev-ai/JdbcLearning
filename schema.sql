-- Database Schema for Stock Management JDBC Reference

CREATE DATABASE IF NOT EXISTS stock_management;
USE stock_management;

DROP TABLE IF EXISTS products;

CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    active BOOLEAN DEFAULT TRUE,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    quantity INT DEFAULT 0,
    sku VARCHAR(50) UNIQUE NOT NULL
);

