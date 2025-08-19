# Ecommerce-Complaint-Management-System-in-Java
🛒 E-Commerce Complaint Management System (Java)
📖 Overview

This is a console-based Complaint Management System written in Java.
It allows customers to register reviews, rankings, and complaints about products and companies.
The project demonstrates Object-Oriented Programming (OOP) concepts such as:

Encapsulation → Private attributes with getters

Inheritance → Review, Ranking, and Complaint inherit from Feedback

Abstraction → Feedback is abstract and forces subclasses to implement getType()

Polymorphism → Same methods handle different feedback types

All feedback is stored permanently in a local file (complaints.txt).

⚡ Features

✅ Add Review for a product/company
✅ Add Ranking for a product/company
✅ Add Complaint for a product/company
✅ View all feedback or filter by type
✅ Data persistence using files
✅ Console-based menu system

🛠️ Tech Stack

Language: Java (Core)

Paradigm: Object-Oriented Programming (OOP)

Storage: Local file system (complaints.txt)

📂 Project Structure
ComplaintManagementSystem.java   # Main program
complaints.txt                   # Stores feedback permanently (auto-created)
README.md                        # Project documentation

▶️ How to Run

Clone this repository:

git clone https://github.com/your-username/complaint-management-system-java.git
cd complaint-management-system-java


Compile the program:

javac ComplaintManagementSystem.java


Run the program:

java ComplaintManagementSystem

📋 Usage Example
===== Complaint Management System =====
1. Add Review
2. Add Ranking
3. Add Complaint
4. View All Feedback
5. View Reviews Only
6. View Rankings Only
7. View Complaints Only
8. Exit

Enter choice: 1
Available products: [toys, powder, shampoo, dress]
Enter product: toys
Available companies: [johnson, fairy days, dons, kosin]
Enter company: johnson
Enter your message (or ranking number): "Very good quality!"
Review saved successfully!

📌 Future Improvements

Add search functionality (filter complaints by product or company)

Generate summary reports (average ranking, most complaints, etc.)

Export feedback to CSV/Excel

Build a GUI version (Swing/JavaFX)
