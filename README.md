# Library Management System

## Project Overview
This is a simple **Java-based Library Management System** that demonstrates core **OOP concepts**:

- **Encapsulation**: private fields, getters/setters  
- **Inheritance**: ReferenceBook → LibraryBook → BookItem  
- **Polymorphism**: overridden `issueBook()`  
- **Abstraction**: abstract `BookItem` class  

The system allows issuing and returning books, and handles **reference books** that cannot be issued.

---

## Features
- Add books with title, ID, author, and optional description  
- Issue books to students with **method overloading**  
- Return books to update availability  
- Reference books cannot be issued (**method overriding**)  
- Static utility methods: display system message, count total books  
- Demonstrates **constructor overloading** and **static constants**

---

## Class Structure

| Class | Purpose |
|-------|--------|
| `BookItem` | Abstract base class with common fields and abstract method |
| `LibraryBook` | Concrete book class; handles availability and issuedTo, supports overloaded constructors and methods |
| `ReferenceBook` | Subclass; overrides `issueBook()` to restrict issuing |
| `LibraryUtility` | Main driver class with static methods for system operations |

---

## How to Run
1. Open the project in **IntelliJ IDEA** or any Java IDE  
2. Run `LibraryUtility.java` (contains `main` method)  
3. Observe console output for book issuance, return, and book details  

---

# Author
Shivanshu Sharma – Java Full Stack Batch
