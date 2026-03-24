# 📚 Library Fine Management System

## 📌 Overview

The **Library Fine Management System** is a web-based application designed to automate and simplify the process of managing book issues, returns, and fine calculations in a library.

The system allows users to:

* Issue books
* Return books
* View all transaction records

It automatically calculates fines for late returns, ensuring accuracy and reducing manual work.

---

## 🎯 Objectives

* Automate library book issue and return process
* Calculate fines for late returns automatically
* Maintain records of all transactions
* Provide an easy-to-use web interface
* Reduce manual errors and save time

---

## 🛠️ Technologies Used

* **Java** – Backend programming
* **Spring Boot** – Web framework
* **Spring Data JPA** – Database operations
* **MySQL** – Database
* **Thymeleaf** – Frontend templates
* **HTML & CSS** – UI design
* **Maven** – Build tool

---

## 🚀 Features

* Efficient book issue and return system
* Automatic fine calculation based on delay
* Stores and displays transaction details
* User-friendly interface
* Error handling for invalid inputs

---

## 📂 Project Scope

* Handles issuing and returning of books efficiently
* Calculates fines accurately
* Stores all transaction details
* Provides simple web pages for user interaction

---

## 🏗️ System Architecture

The project follows **MVC (Model-View-Controller)** architecture:

* **Controller** → Handles requests
* **Service** → Business logic processing
* **Repository** → Database interaction
* **View (Thymeleaf)** → User interface

---

## 📦 Modules Description

### 📖 Issue Book

* Enter Book ID, Student ID, Issue Date, Due Date
* Maximum **3 books per student** allowed
* Due date auto-calculated (15 days)

### 🔄 Return Book

* Enter Book ID and Return Date
* Fine calculated automatically
* Displays error messages for invalid inputs

### 📊 View Records

* Shows all issued and returned books
* Displays Issue Date, Due Date, Return Date
* Shows fine amount (₹)

---

## 🗄️ Database Design

### Table: `book_records`

| Column Name | Description |
| ----------- | ----------- |
| id          | Primary Key |
| book_id     | Book ID     |
| student_id  | Student ID  |
| issue_date  | Issue Date  |
| due_date    | Due Date    |
| return_date | Return Date |
| fine        | Fine Amount |

---

## 🔗 API Endpoints

| Method | Endpoint           | Description     |
| ------ | ------------------ | --------------- |
| POST   | `/library/issue`   | Issue a book    |
| POST   | `/library/return`  | Return a book   |
| GET    | `/library/records` | Get all records |

---

## ⚙️ Working of System

1. User opens home page
2. Selects operation (Issue / Return / View Records)
3. Data sent to controller
4. Service processes logic
5. Repository interacts with database
6. Results displayed on UI

---

## ✅ Advantages

* Saves time
* Reduces manual errors
* Easy to use
* Accurate fine calculation
* Organized data management

---

## 📸 Output Screens

* Home Page
  <img width="982" height="535" alt="image" src="https://github.com/user-attachments/assets/23c49d38-8444-4091-ac4b-8a2848aeffaa" />

* Book Issue Page
* <img width="983" height="523" alt="image" src="https://github.com/user-attachments/assets/3283b372-1ba0-43e1-9082-80c4eb448290" />

* Book Return Page
* <img width="898" height="477" alt="image" src="https://github.com/user-attachments/assets/0ac48f0e-ff00-46ee-ac45-94c7fc75eaa7" />

* View Records Page
* <img width="939" height="499" alt="image" src="https://github.com/user-attachments/assets/78c13417-f09b-4a9e-bef8-dca216d12c26" />



---

## 📌 Conclusion

The **Library Fine Management System** successfully automates book issuing and returning while accurately calculating fines. It replaces manual record-keeping with a reliable digital solution, reducing errors and saving time.

Built using modern technologies like Java, Spring Boot, and MySQL, the project demonstrates practical web development skills and provides a scalable solution for library management.

---

## 🔮 Future Enhancements

* User authentication system
* Admin dashboard
* Email/SMS notifications
* Integration with barcode system
