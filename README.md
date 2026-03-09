# ForoHub API REST

API REST para gestión de tópicos de un foro, desarrollada con Spring Boot. Permite crear, listar, actualizar y eliminar tópicos, con autenticación segura mediante JWT.

---

## Tecnologías utilizadas

- Java 17
- Spring Boot 3.3.9
- Spring Security
- Spring Data JPA / Hibernate
- MySQL
- Flyway (migraciones de base de datos)
- Auth0 java-jwt 4.5.0
- Lombok
- Maven

---

## Funcionalidades

### Autenticación
- `POST /login` — Pública. Recibe credenciales y devuelve un token JWT.
- Todos los demás endpoints requieren el token en el header `Authorization: Bearer <token>`.

### Tópicos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `POST` | `/topicos` | Registrar un nuevo tópico |
| `GET` | `/topicos` | Listar tópicos (paginado, ordenado por fecha) |
| `GET` | `/topicos/{id}` | Ver detalle de un tópico |
| `PUT` | `/topicos/{id}` | Actualizar un tópico existente |
| `DELETE` | `/topicos/{id}` | Eliminar un tópico |

---

## Reglas de negocio

- No se permiten tópicos con el mismo **título y mensaje** (duplicados).
- Al crear un tópico, la **fecha de creación** se asigna automáticamente.
- El **status** inicial de todo tópico es `ABIERTO`.
- Status disponibles: `ABIERTO`, `CERRADO`, `NO_RESPONDIDO`, `SOLUCIONADO`.
- Los campos `titulo`, `mensaje`, `autor` y `curso` son obligatorios al registrar.

---



---

## Configuración

### Base de datos

Crear la base de datos en MySQL:

```sql
CREATE DATABASE forohub_api;
```

Insertar un usuario de prueba (contraseña: `12345`):

```sql
INSERT INTO usuarios (login, contrasena) VALUES ('admin@forohub.com', '$2a$10$P.XRcqISexQ6dkSNiWlM0OZTrHGaVy2O5fJmV7cWd.pbi41XsbQEm');
```

### application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost/forohub_api
spring.datasource.username=root
spring.datasource.password=tu_password

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.error.include-stacktrace=never

api.security.token.secret=${JWT_SECRET:12345}
```

---

## Cómo ejecutar

1. Clonar el repositorio
2. Configurar `application.properties` con tus credenciales de MySQL
3. Ejecutar la aplicación con Maven:

```bash
./mvnw spring-boot:run
```

Las migraciones de Flyway se ejecutan automáticamente al iniciar.

---

## Ejemplos de uso

### Login
```http
POST /login
Content-Type: application/json

{
  "login": "admin@forohub.com",
  "contrasena": "12345"
}
```

Respuesta:
```json
{
  "tokenJWT": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Registrar tópico
```http
POST /topicos
Authorization: Bearer <token>
Content-Type: application/json

{
  "titulo": "¿Cómo funciona Spring Security?",
  "mensaje": "Tengo dudas sobre la configuración de JWT",
  "autor": "usuario123",
  "curso": "Spring Boot"
}
```

### Listar tópicos
```http
GET /topicos
Authorization: Bearer <token>
```

---

## Manejo de errores

| Código | Causa |
|--------|-------|
| `400` | Datos inválidos o tópico duplicado |
| `403` | Token no enviado o inválido |
| `404` | Tópico no encontrado |

---

## Autor
Bastián Muñoz Díaz [Bmunozdiaz](https://github.com/Bmunozdiaz)