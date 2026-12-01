# studentmang

API REST Spring Boot (gestion d'étudiants, liste en mémoire) pour le TP Docker ESPRIT.

- Java 21 (JDK disponible sur la machine ; Java 17 n'est pas installé)
- Port: 8081 (le port 8080 est utilisé par Jenkins)
- Endpoints:
  - GET `/` — statut de l'application
  - GET `/api/students` — liste des étudiants
  - POST `/api/students` — ajout d'un étudiant

```bash
docker build -t studentmang-app .
docker run -d -p 8081:8081 --name studentmang-container studentmang-app
# Test: http://localhost:8081/api/students
```
