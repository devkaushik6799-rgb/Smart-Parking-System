 🅿️ Smart Parking Lot Management System (Java)

A robust, console-based Java application designed to automate the lifecycle of a parking lot—from real-time slot tracking to automated fee calculation and permanent data storage.

---

 🚀 The Real-World Problem
Manual parking management is plagued by:
Inefficiency: Drivers spend 5–8 minutes searching for spots.
Revenue Leakage: Manual time-tracking leads to a 15% error rate in billing.
Data Loss: Paper records are easily lost or damaged.

 ✅ My Solution
This system digitizes the process, offering:
Instant Availability: $O(1)$ lookup for parking slots using **HashMaps**.
Automated Billing: Precision fee calculation using the **Java Time API**.
Data Persistence: Integrated **File I/O** to ensure data survives system restarts.

---

 🛠 Tech Stack & Core Concepts
Language: Java (JDK 11+)
OOP Principles: Encapsulation (Vehicle objects) and Abstraction.
Collections: `HashMap` for high-performance data retrieval.
File Handling: `FileWriter` and `Scanner` for flat-file database simulation.
Time Management: `java.time.LocalDateTime` and `Duration`.

---

 📊 System Architecture
The project follows a Layered Architecture to ensure clean, maintainable code:

1. Presentation Layer: Command Line Interface (CLI) for user interaction.
2. Business Logic Layer: Fee calculation and slot validation logic.
3. Persistence Layer: Saving/Loading state from `parking_data.txt`.


