# 🎓 SpringBootCrudDB

A Spring Boot CRUD application for managing student records, using Spring Data JPA and MySQL. 🚀

## ✨ Features
- ➕ Create, read, update and delete students
- 🔍 Filter students by age
- 📧 Look up a student by email

## 🛠️ Tech Stack
- ☕ Java 21
- 🍃 Spring Boot 4.2.0
- 🗄️ Spring Data JPA / Hibernate
- 🐬 MySQL 8

## 📋 Prerequisites
- ☕ JDK 21
- 🐬 MySQL running on port 3306
- 📦 Maven (or the Maven wrapper included in the project)

## ⚙️ Setup
1. 📥 Clone the repo:
   ```bash
   git clone https://github.com/<your-username>/SpringBootCrudDB.git
   ```
2. 🗄️ Create the database:
   ```sql
   CREATE DATABASE studentsspringbootcruddb;
   ```
3. 🔑 Set your MySQL username and password in `src/main/resources/application.properties`.
4. ▶️ Run the app:
   ```bash
   ./mvnw spring-boot:run
   ```

🌐 The app starts on `http://localhost:9091`.

## 🔗 API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| 📝 POST | `/create` | Add a student |
| 📚 GET | `/getAllStudents` | List all students |
| 🔎 GET | `/get/{roll}` | Get a student by roll |
| ✏️ PUT | `/updateStudentByRoll` | Update a student |
| 🗑️ DELETE | `/deleteStudentByRoll` | Delete a student |

## 👨‍💻 Author
**B Dinesh** 💙
