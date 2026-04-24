# TP Spring Boot - API REST

## Description
Application Spring Boot permettant de gerer des etudiants et leurs cours via une API REST complete avec persistance en base de donnees H2 et securisee avec Spring Security.

## Technologies utilisees
- Java 21
- Spring Boot 3.5.13
- Spring Data JPA
- Spring Security
- Spring Validation
- H2 Database (en memoire)
- Maven

## Structure du projet
src/main/java/com/AB060/tp/
- controller/StudentController.java
- entity/Student.java
- entity/Course.java
- repository/StudentRepository.java
- repository/CourseRepository.java
- exception/GlobalExceptionHandler.java
- security/SecurityConfig.java
- TpSpringbootApplication.java

## Lancer le projet
export JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64
./mvnw spring-boot:run

L'application demarre sur : http://localhost:8080

## Authentification
| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN + USER |
| abdallahi | 1234 | USER |
| elhacen | 5678 | USER |

## Endpoints API
| Methode | URL | Description |
|---------|-----|-------------|
| GET | /students | Liste tous les etudiants |
| POST | /students | Creer un etudiant |
| GET | /students/{id} | Recuperer un etudiant par ID |
| PUT | /students/{id} | Modifier un etudiant |
| DELETE | /students/{id} | Supprimer un etudiant |
| GET | /students/search?name=Ali | Recherche par nom |
| GET | /students/page?page=0&size=5 | Pagination |

## Exemple de requete POST
{
  "name": "Ali",
  "email": "ali@test.com"
}

## Console H2
URL : http://localhost:8080/h2-console
JDBC URL : jdbc:h2:mem:testdb
Username : sa
Password : (vide)

## Auteur
AB3288 - SUPNUM Mauritanie
