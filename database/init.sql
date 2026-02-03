-- Script para criar o banco de dados PostgreSQL
-- Execute este script como usuário postgres ou com permissões de superusuário

-- Criar banco de dados (se não existir)
CREATE DATABASE controle_gastos;

-- Conectar ao banco de dados
\c controle_gastos;

-- As tabelas serão criadas automaticamente pelo Hibernate
-- com a configuração spring.jpa.hibernate.ddl-auto=update

-- Se preferir criar manualmente, descomente as linhas abaixo:
/*
CREATE TABLE expense (
    id BIGSERIAL PRIMARY KEY,
    amount DECIMAL(19, 2) NOT NULL,
    category VARCHAR(255),
    description VARCHAR(255),
    date DATE
);
*/
