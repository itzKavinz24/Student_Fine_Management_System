# Student Fine Management System

## Overview

The Student Fine Management System is a console-based Java application designed to manage student fine records using role-based access control. The system allows administrators, cashiers, and students to perform specific operations based on their assigned roles.

This project demonstrates the implementation of Object-Oriented Programming (OOP) principles and Java Collections without using a database.

---

## Features

### Admin

* Add payment
* Delete payment
* Update payment
* View all payments
* View payments by specific date
* View payments within a date range

### Cashier

* Add payment
* Delete payment
* Update payment

### Student

* View profile
* Edit profile
* View own payment records

---

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Java Collections (HashMap, ArrayList)
* Java Time API (LocalDate)
* Git & GitHub

---

## Project Structure

* `User` – Stores user details (ID, name, email, password, role)
* `Payment` – Stores payment details (ID, amount, email, date)
* `PaymentService` – Handles payment operations (CRUD, filtering, calculations)
* `StudentManagementSystem` – Main class with role-based menus

---

## How to Run

1. Clone the repository:

   ```
   git clone https://github.com/itzKavinz24/Student_Fine_Management_System.git
   ```

2. Open the project in Eclipse or any Java IDE.

3. Run the `StudentManagementSystem` class.

---

## Functional Highlights

* Role-based login system
* Secure access control
* Payment filtering by date and date range
* Profile management
* Modular and structured code design

---

## Future Improvements

* Database integration (MySQL)
* Password encryption
* GUI implementation (JavaFX/Swing)
* Payment ID validation
* Email update synchronization in user map

---

## Author

Kavin


