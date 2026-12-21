# 🎓 Student Management System

A full-stack web application built with **Java, Spring Boot, and MySQL** to streamline student records, course enrollments, and administrative workflows.

## ✨ Key Features
- **CRUD Operations:** Add, view, update, and delete student profiles and academic details.
- **RESTful API Architecture:** Clean separation between Controller, Service, and Repository layers.
- **Database Integration:** Persistent data storage using MySQL and Spring Data JPA / Hibernate.
- **Input Validation & Exception Handling:** Structured error responses for invalid requests.

## 🛠️ Tech Stack
- **Backend:** Java, Spring Boot, Spring Data JPA, REST APIs
- **Frontend:** HTML5, CSS3, JavaScript *(update if using React or Thymeleaf)*
- **Database:** MySQL
- **Tools:** Maven, Git, Postman

## ⚙️ How to Run Locally
1. **Clone the repository:**
   ```bash
   git clone https://github.com
   ```
2. **Configure the database:**
   - Open `src/main/resources/application.properties`
   - Update `spring.datasource.username` and `spring.datasource.password` with your local MySQL credentials.
3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```
4. Open your browser or Postman and test at `http://localhost:8080`.
