# TP Spring Boot - API REST

## Description
Application Spring Boot permettant de gerer des etudiants et leurs cours via une API REST complete avec persistance en base de donnees H2, securisee avec Spring Security et JWT, et documentee avec Swagger UI.

## Technologies utilisees
- Java 21
- Spring Boot 3.5.13
- Spring Data JPA
- Spring Security + JWT (jjwt 0.12.7)
- Spring Validation
- H2 Database (en memoire)
- Swagger / OpenAPI (springdoc 2.8.6)
- Maven

## Structure du projet
src/main/java/com/AB060/tp/
- controller/StudentController.java
- controller/AuthController.java
- controller/AuthRequest.java
- entity/Student.java
- entity/Course.java
- repository/StudentRepository.java
- repository/CourseRepository.java
- exception/GlobalExceptionHandler.java
- security/SecurityConfig.java
- security/JwtService.java
- security/JwtAuthFilter.java
- security/UserInfoUserDetailsService.java
- config/CorsConfig.java
- config/OpenApiConfig.java
- config/PermissionInitializer.java
- TpSpringbootApplication.java

## Lancer le projet
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
./mvnw spring-boot:run

L'application demarre sur : http://localhost:8080

## Authentification JWT

### 1. Login pour obtenir le token
POST /auth/login
{
  "username": "admin",
  "password": "admin123"
}

### 2. Utiliser le token
Ajouter dans le header de chaque requete :
Authorization: Bearer <token>

## Utilisateurs disponibles
| Username  | Password | Role       |
|-----------|----------|------------|
| admin     | admin123 | ADMIN+USER |
| abdallahi | 1234     | USER       |
| elhacen   | 5678     | USER       |

## Endpoints API
| Methode | URL                          | Description              |
|---------|------------------------------|--------------------------|
| POST    | /auth/login                  | Login et obtenir token   |
| GET     | /students                    | Liste tous les etudiants |
| POST    | /students                    | Creer un etudiant        |
| GET     | /students/{id}               | Recuperer par ID         |
| PUT     | /students/{id}               | Modifier un etudiant     |
| DELETE  | /students/{id}               | Supprimer un etudiant    |
| GET     | /students/search?name=Ali    | Recherche par nom        |
| GET     | /students/page?page=0&size=5 | Pagination               |

## Exemple de requete POST /students
{
  "name": "Ali",
  "email": "ali@test.com"
}

## Documentation Swagger
URL : http://localhost:8080/swagger-ui/index.html

Pour tester avec Swagger :
1. Faire POST /auth/login pour obtenir le token
2. Cliquer sur Authorize en haut a droite
3. Entrer : Bearer <token>
4. Tester les endpoints

## Console H2
URL : http://localhost:8080/h2-console
JDBC URL : jdbc:h2:mem:testdb
Username : sa
Password : (vide)

## Auteur
- AB3288 - SUPNUM Mauritanie
- 7abibaelbechir - SUPNUM Mauritanie
