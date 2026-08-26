-- Create database if it does not already exist
CREATE DATABASE IF NOT EXISTS telusko;
USE telusko;

-- Create enrolled_users table
CREATE TABLE IF NOT EXISTS enrolled_users (
    uemail VARCHAR(100) NOT NULL,
    uname VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    ucity VARCHAR(50) DEFAULT NULL,
    PRIMARY KEY (uemail)
);