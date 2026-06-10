# 🛒 Product Management REST API

## Week 3 — Assignment 1: Spring Boot Core

A **RESTful API** for Product Management built with Spring Boot, Spring Data JPA, and MySQL. Implements layered architecture with full CRUD operations and search/filter endpoints, tested using Postman.

---

## 📌 About

This application exposes REST API endpoints to manage products — create, read, update, delete, search by name, filter by category, and filter by price range. It follows a clean layered architecture pattern and uses Spring Data JPA for database operations.

---

## 🚀 API Endpoints

### CRUD Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/products` | Create a new product |
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |

### Search & Filter

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products/search?name=keyword` | Search by product name |
| GET | `/api/products/category/{category}` | Filter by category |
| GET | `/api/products/price?min=100&max=500` | Filter by price range |

---

## 🧠 Concepts Demonstrated

### 1. REST APIs
- `@RestController` — Defines RESTful controller
- `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` — HTTP method mappings
- `@RequestBody`, `@PathVariable`, `@RequestParam` — Request data binding
- `ResponseEntity` — Custom HTTP status codes (201 Created, 200 OK, 404 Not Found)

### 2. Layered Architecture
- **Controller Layer** — `ProductController.java` handles HTTP requests
- **Service Layer** — `ProductService.java` contains business logic
- **Repository Layer** — `ProductRepository.java` interacts with the database
- **Model Layer** — `Product.java` is the JPA entity
- **Exception Layer** — `GlobalExceptionHandler.java` for centralized error handling

### 3. Spring Data JPA with MySQL
- `JpaRepository` — Built-in CRUD methods (`save`, `findAll`, `findById`, `delete`)
- Custom query methods — `findByNameContainingIgnoreCase`, `findByPriceBetween`
- `@Entity`, `@Table`, `@Id`, `@GeneratedValue` — JPA annotations
- `spring.jpa.hibernate.ddl-auto=update` — Auto table creation

### 4. Exception Handling
- `ResourceNotFoundException` — Custom 404 exception with `@ResponseStatus`
- `@ControllerAdvice` + `@ExceptionHandler` — Global exception handling
- Structured JSON error responses with timestamp, status, message

---

## 📁 Project Structure

```
Week3_Assignment1/
├── pom.xml
├── database_setup.sql
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── productmanagement/
        │           ├── ProductManagementApplication.java    # Main class
        │           ├── controller/
        │           │   └── ProductController.java           # REST endpoints
        │           ├── service/
        │           │   └── ProductService.java              # Business logic
        │           ├── repository/
        │           │   └── ProductRepository.java           # JPA repository
        │           ├── model/
        │           │   └── Product.java                     # Entity class
        │           └── exception/
        │               ├── ResourceNotFoundException.java
        │               └── GlobalExceptionHandler.java
        └── resources/
            └── application.properties                       # DB config
```

---

## ⚙️ Prerequisites & Setup

### 1. Requirements
- Java 17+
- Maven
- MySQL Server
- Postman (for API testing)

### 2. Create MySQL Database

```sql
CREATE DATABASE IF NOT EXISTS product_db;
```

Or run: `mysql -u root -p < database_setup.sql`

### 3. Configure Database

Update `src/main/resources/application.properties` if needed:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/product_db
spring.datasource.username=root
spring.datasource.password=root
```

### 4. Build and Run

```bash
# Navigate to project directory
cd Week3_Assignment1

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080`

---

## 🧪 Testing with Postman

### 1. Create a Product
```
POST http://localhost:8081/api/products
Content-Type: application/json

{
    "name": "iPhone 15",
    "description": "Apple smartphone with A16 chip",
    "price": 79999.00,
    "category": "Electronics",
    "quantity": 50
}
```
**Expected:** 201 Created

### 2. Get All Products
```
GET http://localhost:8081/api/products
```
**Expected:** 200 OK with JSON array

### 3. Get Product by ID
```
GET http://localhost:8081/api/products/1
```
**Expected:** 200 OK with product JSON

### 4. Update Product
```
PUT http://localhost:8081/api/products/1
Content-Type: application/json

{
    "name": "iPhone 15 Pro",
    "description": "Apple smartphone with A17 Pro chip",
    "price": 134900.00,
    "category": "Electronics",
    "quantity": 30
}
```
**Expected:** 200 OK with updated product

### 5. Delete Product
```
DELETE http://localhost:8081/api/products/1
```
**Expected:** 200 OK with success message

### 6. Search by Name
```
GET http://localhost:8081/api/products/search?name=iphone
```

### 7. Filter by Category
```
GET http://localhost:8081/api/products/category/Electronics
```

### 8. Filter by Price Range
```
GET http://localhost:8081/api/products/price?min=1000&max=25000
```

### 9. Test Error Handling
```
GET http://localhost:8081/api/products/999
```
**Expected:** 404 Not Found with JSON error response:
```json
{
    "timestamp": "2026-05-30T10:30:00",
    "status": 404,
    "error": "Not Found",
    "message": "Product not found with ID: 999"
}
```

---

## 🛠️ Technologies Used

- **Framework:** Spring Boot 3.2.5
- **ORM:** Spring Data JPA / Hibernate
- **Database:** MySQL 8.0
- **Build Tool:** Maven
- **API Testing:** Postman
- **Language:** Java 17

---

## 👤 Author

**Gonuguntala Jaikar Ramu**

---
