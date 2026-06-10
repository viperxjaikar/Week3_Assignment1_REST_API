-- =============================================
-- Product Management API - Database Setup
-- Author: Gonuguntala Jaikar Ramu
-- =============================================

-- Create the database
CREATE DATABASE IF NOT EXISTS product_db;

-- Use the database
USE product_db;

-- Note: The 'products' table will be auto-created by Spring JPA (ddl-auto=update)
-- Below is for manual reference or inserting sample data

-- Sample data (optional)
INSERT INTO products (name, description, price, category, quantity) VALUES
('iPhone 15',       'Apple smartphone with A16 chip',         79999.00,  'Electronics',  50),
('Samsung Galaxy S24', 'Samsung flagship phone',              69999.00,  'Electronics',  40),
('Sony WH-1000XM5', 'Noise cancelling headphones',           24999.00,  'Electronics',  100),
('Nike Air Max',     'Running shoes',                         8999.00,   'Footwear',     200),
('Adidas Ultraboost','Premium running shoes',                 12999.00,  'Footwear',     150),
('The Alchemist',    'Novel by Paulo Coelho',                 399.00,    'Books',        500),
('Clean Code',       'Programming book by Robert C. Martin',  2499.00,   'Books',        80),
('Dell Monitor 27"', '4K IPS display',                        22999.00,  'Electronics',  30),
('Yoga Mat',         'Premium exercise mat',                   1299.00,  'Fitness',      300),
('Protein Powder',   'Whey protein 1kg',                      1999.00,  'Fitness',      250);
