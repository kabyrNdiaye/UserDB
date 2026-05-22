-- Script d'initialisation de la base de données pour gestusers4
-- À exécuter une seule fois avant de déployer l'application.
--
-- Commande : mysql -u root -p < init_db.sql

CREATE DATABASE IF NOT EXISTS gestusers
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE gestusers;

CREATE TABLE IF NOT EXISTS utilisateurs (
    id       INT          AUTO_INCREMENT PRIMARY KEY,
    nom      VARCHAR(100) NOT NULL,
    prenom   VARCHAR(100) NOT NULL,
    login    VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- Utilisateur de test (optionnel)
-- INSERT INTO utilisateurs (nom, prenom, login, password)
-- VALUES ('Admin', 'Super', 'admin', 'admin123');
