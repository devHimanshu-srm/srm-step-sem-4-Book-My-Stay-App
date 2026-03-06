# Book-My-Stay App

## Overview

**Book-My-Stay App** is a simple Java-based hotel room management application developed to demonstrate core object-oriented programming concepts and basic system design.

The project is structured around multiple use cases, each introducing a new concept such as abstraction, inheritance, and centralized inventory management.

The goal of this project is to simulate how a hotel booking system manages room types and availability while gradually improving the design and scalability of the system.

---

## Features

### UC1 – Application Entry & Welcome Message

* Basic entry point for the application.
* Displays a welcome message when the program starts.

### UC2 – Basic Room Types & Static Availability

* Introduces the **Room domain model** using an abstract class.
* Implements room types using **inheritance**:

  * Single Room
  * Double Room
  * Suite Room
* Demonstrates **polymorphism** by referencing objects through the `Room` type.
* Room availability is stored using simple variables.

### UC3 – Centralized Room Inventory Management

* Replaces scattered availability variables with a centralized structure.
* Introduces **HashMap** to store room availability.
* Provides controlled methods to:

  * Retrieve room availability
  * Update room counts
* Demonstrates the concept of a **single source of truth** for managing system state.

---

## Technologies Used

* **Java**
* **Object-Oriented Programming (OOP)**
* **HashMap Data Structure**
* **IntelliJ IDEA**

---

## Project Structure

```
BookMySTAY
│
├── src
│   ├── UC1
│   │   └── HotelBookingApp.java
│   │
│   ├── UC2
│   │   ├── Room.java
│   │   ├── SingleRoom.java
│   │   ├── DoubleRoom.java
│   │   └── SuiteRoom.java
│   │
│   └── UC3
│       ├── RoomInventory.java
│       └── InventoryApp.java
│
└── README.md
```

---

## Key Concepts Demonstrated

* Abstraction
* Inheritance
* Polymorphism
* Encapsulation
* HashMap usage
* Separation of concerns
* Centralized state management

---

## How to Run the Application

1. Clone the repository.

```
git clone <repository-url>
```

2. Open the project in **IntelliJ IDEA**.

3. Navigate to the desired use case.

4. Run the corresponding main class.

Example:

```
UC1 → HotelBookingApp.java
UC2 → HotelApp.java
UC3 → InventoryApp.java
```

---

## Learning Objective

This project was developed as part of a structured learning exercise to understand how real-world applications evolve from simple implementations to more scalable system designs.

---

## Author

**Himanshu Bagga**

Computer Science Student
Focused on learning backend development with **Java, Spring Boot, and system design concepts**.
