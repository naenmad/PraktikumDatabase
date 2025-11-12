-- Database: praktikum_database
-- Script untuk membuat struktur database Task Manager

-- Buat database jika belum ada
CREATE DATABASE IF NOT EXISTS praktikum_database;
USE praktikum_database;

-- Tabel Users
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    fullname VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'user',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabel Tasks
CREATE TABLE IF NOT EXISTS tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    deadline DATE NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'Pending',
    user_id INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Insert data dummy untuk users
INSERT INTO users (username, password, fullname, role) VALUES
('admin', 'admin123', 'Administrator', 'admin'),
('user1', 'password123', 'John Doe', 'user'),
('user2', 'password123', 'Jane Smith', 'user');

-- Insert data dummy untuk tasks
INSERT INTO tasks (title, description, deadline, status, user_id) VALUES
('Belajar Java', 'Mempelajari konsep OOP di Java', '2025-11-20', 'Pending', 2),
('Praktikum Database', 'Mengerjakan tugas database management', '2025-11-25', 'Pending', 2),
('Project Akhir', 'Menyelesaikan project akhir semester', '2025-12-15', 'Pending', 2),
('Tugas Algoritma', 'Implementasi sorting algorithms', '2025-11-18', 'Done', 3),
('Report Mingguan', 'Membuat laporan progress mingguan', '2025-11-22', 'Pending', 3);

-- Query untuk melihat semua data
SELECT * FROM users;
SELECT * FROM tasks;

-- Query untuk melihat tasks dengan info user
SELECT 
    t.id,
    t.title,
    t.description,
    t.deadline,
    t.status,
    u.fullname as user_name
FROM tasks t
JOIN users u ON t.user_id = u.id
ORDER BY t.deadline ASC;
