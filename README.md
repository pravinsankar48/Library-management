# 📚 Library Management System
**Author:** Pravinsankar A.G  
**Tech:** Java · OOP · Collections · ArrayList · HashMap

## Features
- 📖 Book CRUD — Add, View, Search, Delete
- 👥 Member CRUD — Add, View, Remove
- 📤 Issue Books — with due date selection
- 📥 Return Books — auto fine calculation (₹2/day overdue)
- 📊 Dashboard — live stats summary

## How to Run

```bash
cd src
javac Book.java Member.java IssueRecord.java LibraryManagementSystem.java
java LibraryManagementSystem
```

## Project Structure
```
LibraryManagementSystem/
└── src/
    ├── Book.java                    # Book model
    ├── Member.java                  # Member model
    ├── IssueRecord.java             # Issue/Return record with fine logic
    └── LibraryManagementSystem.java # Main app & menu system
```

## Concepts Used
- Object-Oriented Programming (Classes, Encapsulation)
- Java Collections — `ArrayList`, `Stream`, `filter()`
- `java.time.LocalDate` for date handling
- `ChronoUnit.DAYS.between()` for fine calculation
- Console-based menu-driven UI
