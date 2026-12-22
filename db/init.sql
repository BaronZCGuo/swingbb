SHOW DATABASES;
SELECT user, host, plugin FROM mysql.user;

-- 初始化脚本：docker exec -i mysql mysql -uroot -prootroot
-- create database: swingbb
CREATE DATABASE IF NOT EXISTS swingbb
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

CREATE USER IF NOT EXISTS 'swingbb'@'%' IDENTIFIED BY 'swingbb.123';

--GRANT ALL PRIVILEGES ON swingbb.* TO 'swingbb'@'%';

--FLUSH PRIVILEGES;


-- 初始化脚本：docker exec -i mysql mysql -uroot -prootroot swingbb < db/init.sql
CREATE TABLE IF NOT EXISTS users (
    userid      BIGINT UNSIGNED NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username    VARCHAR(64)     NOT NULL COMMENT '用户名',
    create_date DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_date DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (userid),
    UNIQUE KEY uk_users_username (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户表';

INSERT IGNORE INTO users (username) VALUES ('Alice'), ('Bob'), ('World');
