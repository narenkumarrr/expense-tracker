# Xpens – Expense Tracker Backend

Xpens is a backend expense tracker application developed as part of my learning journey from **core Java** to **Spring Boot backend development**. The project originally started as a console-based Java program and was later refactored into a RESTful backend to understand real-world backend architecture and REST API design.

---

## 🚀 Tech Stack
- Java  
- Spring Boot  
- REST APIs  
- Maven  
- In-memory storage (ArrayList)  
- Thunder Client (API testing)

---

## ✨ Features
- Add a new expense  
- View all expenses  
- Update an expense by ID  
- Delete an expense by ID  
- Calculate total expenses  

---

## 🏗️ Project Architecture
The project follows a layered architecture:

- **Controller Layer** – Handles HTTP requests and responses  
- **Service Layer** – Contains all business logic  
- **Model Layer** – Represents expense data  

This structure helped me understand separation of concerns and how Spring Boot manages dependency injection and application flow.

---

## 🔗 API Endpoints

| Method | Endpoint | Description |
|------|---------|------------|
| GET | `/api/expenses` | Get all expenses |
| POST | `/api/expenses` | Add a new expense |
| PUT | `/api/expenses/{id}` | Update an expense |
| DELETE | `/api/expenses/{id}` | Delete an expense |
| GET | `/api/expenses/total` | Get total expense |

---

## 🧪 Testing
All APIs were tested using **Thunder Client** inside VS Code to simulate real client requests and verify correct behavior.

---

## 📈 Project Evolution
- **v1** – Console-based Java expense manager  
- **v2** – Spring Boot REST APIs with in-memory storage  
- **v3** – Input validation and error handling (planned)  
- **v4** – Database integration using MySQL and JPA (planned)  
- **v5** – Frontend integration (planned)  

---

## 📌 Notes
This project focuses on backend fundamentals and clean REST API design.  
Further improvements are planned as part of my continuous learning roadmap.
