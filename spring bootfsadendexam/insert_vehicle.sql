CREATE DATABASE IF NOT EXISTS fsadendexam;
USE fsadendexam;

CREATE TABLE IF NOT EXISTS vehicle (
    id INT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    vehicle_date DATE,
    status VARCHAR(50),
    vehicle_type VARCHAR(50),
    price DOUBLE,
    PRIMARY KEY (id)
);

INSERT INTO vehicle (name, description, vehicle_date, status, vehicle_type, price)
VALUES ('Pranathi Vehicle', 'Vehicle record inserted manually', CURDATE(), 'Active', 'Car', 2006.00);

SELECT * FROM vehicle;
