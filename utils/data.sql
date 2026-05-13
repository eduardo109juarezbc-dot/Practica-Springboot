-- Crear la base de datos (si aún no existe)
CREATE DATABASE IF NOT EXISTS practicaSpring;
USE practicaSpring;

-- La tabla la crea Hibernate al arrancar la app (ddl-auto: update)
-- Si quieres crearla manualmente:
CREATE TABLE IF NOT EXISTS productos (
    id     BIGINT       NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(255) NOT NULL,
    precio DOUBLE       NOT NULL,
    PRIMARY KEY (id)
);

-- Datos de ejemplo
INSERT INTO productos (nombre, precio) VALUES
    ('Laptop Dell XPS 15',    24999.99),
    ('Monitor LG 27"',         5499.00),
    ('Teclado Mecánico',       1299.50),
    ('Mouse Logitech MX',       899.00),
    ('Auriculares Sony WH',    3200.00),
    ('Webcam Logitech C920',   1150.75),
    ('SSD Samsung 1TB',        1899.00),
    ('Hub USB-C 7 puertos',     650.00),
    ('Silla Ergonómica',       8500.00),
    ('Escritorio Standing',   12000.00);
