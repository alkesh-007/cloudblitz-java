CREATE TABLE IF NOT EXISTS visitors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

INSERT INTO visitors (name)
SELECT 'Cloudblitz Student'
WHERE NOT EXISTS (
    SELECT 1 FROM visitors WHERE name = 'Cloudblitz Student'
);
