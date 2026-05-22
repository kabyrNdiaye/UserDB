# gestusers4 — Gestion des utilisateurs avec persistance MySQL

Version 4 du projet gestusers. Par rapport à gestusers3, la seule
différence est le remplacement du stockage en mémoire (ArrayList statique)
par une vraie base de données MySQL via JDBC.

## Ce qui a changé

| Fichier | Changement |
|---|---|
| `dao/DBConnection.java` | **Nouveau** — utilitaire de connexion JDBC |
| `dao/UtilisateurDao.java` | **Réécrit** — requêtes SQL au lieu de ArrayList |
| Servlets, JSP, CSS | Inchangés |

## Prérequis

- Java 17+
- Apache Tomcat 10+ (Jakarta EE)
- MySQL 8+ (ou MariaDB 10.6+)
- Pilote JDBC MySQL : `mysql-connector-j-8.x.x.jar`

## Installation

### 1. Créer la base de données

```bash
mysql -u root -p < init_db.sql
```

### 2. Ajouter le driver JDBC

Télécharger `mysql-connector-j` depuis https://dev.mysql.com/downloads/connector/j/
et copier le `.jar` dans `WEB-INF/lib/`.

### 3. Configurer la connexion

Ouvrir `src/main/java/dao/DBConnection.java` et adapter :

```java
private static final String URL      = "jdbc:mysql://localhost:3306/gestusers?useSSL=false&serverTimezone=UTC";
private static final String USER     = "root";
private static final String PASSWORD = "votre_mot_de_passe";
```

### 4. Déployer sur Tomcat

Compiler et déployer le projet (Dynamic Web Project dans Eclipse ou
générer un `.war` et le copier dans `webapps/`).

## Structure du projet

```
gestusers4/
├── init_db.sql                          ← Script SQL d'initialisation
└── src/main/
    ├── java/
    │   ├── beans/
    │   │   └── Utilisateur.java         ← Bean (inchangé)
    │   ├── dao/
    │   │   ├── DBConnection.java        ← NOUVEAU : connexion MySQL
    │   │   └── UtilisateurDao.java      ← MODIFIÉ : CRUD via JDBC
    │   └── servlets/
    │       ├── AddUser.java
    │       ├── DeleteUser.java
    │       ├── ListUser.java
    │       ├── UpdateUser.java
    │       └── Authentication.java
    └── webapp/
        ├── WEB-INF/
        │   ├── web.xml
        │   ├── ajouterUtilisateur.jsp
        │   ├── listerUtilisateurs.jsp
        │   ├── modifierUtilisateur.jsp
        │   └── include/
        │       ├── header.jsp
        │       └── footer.jsp
        └── css/
            └── style.css
```
