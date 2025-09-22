CREATE TABLE IF NOT EXISTS users
(
    id           INT AUTO_INCREMENT PRIMARY KEY,
    email        VARCHAR(40) NOT NULL UNIQUE,
    password     VARCHAR(40) NOT NULL,
    is_enabled BOOLEAN DEFAULT FALSE,
    creation_date DATETIME,
    last_updated DATETIME
) ENGINE = InnoDB;