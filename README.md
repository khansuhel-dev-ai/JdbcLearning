# JDBC Learning & CRUD Reference Implementation

A clean, production-grade Java Database Connectivity (JDBC) reference project demonstrating database operations, connection management best practices, and secure parameterized queries with MySQL.

Designed as an educational and portfolio reference showcasing core JDBC fundamentals and industry conventions.

---

## Key Highlights & Architectural Standards

- **Centralized Connection Management (`DBUtil`)**: Encapsulates database configuration, driver loading via static initialization, and connection lifecycles.
- **SQL Injection Prevention**: All DML operations use parameterized `PreparedStatement` with typed binding (`setBoolean`, `setString`, `setDouble`, etc.).
- **Automatic Resource Cleanup**: Implements modern Java `try-with-resources` (`AutoCloseable`) ensuring guaranteed closure of `Connection`, `PreparedStatement`, and `ResultSet` without memory leaks.
- **Configurable Credentials**: Supports environment variables (`DB_URL`, `DB_USER`, `DB_PASSWORD`) with seamless local fallbacks.
- **Clean CRUD Lifecycle**: Demonstrates batch/iterative insertions, formatted result retrieval, parameterized updates, and deletions in a single end-to-end run.

---

## Database Schema

```sql
CREATE DATABASE IF NOT EXISTS stock_management;
USE stock_management;

CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    active BOOLEAN DEFAULT TRUE,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    quantity INT DEFAULT 0,
    sku VARCHAR(50) UNIQUE NOT NULL
);
```

---

## Project Structure

```text
JdbcLearning/
├── lib/
│   └── mysql-connector-j-26.10.0.jar   # MySQL JDBC Driver
├── src/
│   ├── DBUtil.java                     # Connection factory & JDBC helper methods
│   └── Launch.java                     # Main entry point executing full CRUD lifecycle
├── .vscode/
│   └── settings.json                   # VS Code Java classpath configuration
├── .idea/                              # IntelliJ IDEA project settings
├── .gitignore
└── README.md
```

---

## Quickstart

### Prerequisites
- **Java Development Kit (JDK)**: 17+ (Java 21 recommended)
- **MySQL Server**: 8.0+ running on port `3306`

### 1. Database Setup
Log into your local MySQL server and create the database and table:

```bash
mysql -u root -p < schema.sql # or execute the SQL schema above
```

### 2. Run the Application

#### Option A: Terminal (Single Command)
```bash
java -cp "lib/mysql-connector-j-26.10.0.jar" src/DBUtil.java src/Launch.java
```

#### Option B: VS Code
Open the project folder in VS Code, navigate to `src/Launch.java`, and click **Run** (or press `F5`).

#### Option C: IntelliJ IDEA
Open the project directory in IntelliJ IDEA, open `src/Launch.java`, and click the green **Run (▶)** icon.

---

## Expected Output

```text
Connected to MySQL successfully via DBUtil.

========== 1. INSERTING 5 PRODUCTS ==========
Successfully inserted 5 products!

========== 2. FETCHING ALL PRODUCTS ==========
ID    | Active   | SKU          | Name                   | Price      | Quantity  
--------------------------------------------------------------------------------------
1     | true     | SKU-LAP-101  | Laptop                 | $899.99    | 15        
2     | true     | SKU-MOU-202  | Wireless Mouse         | $25.50     | 50        
3     | true     | SKU-KEY-303  | Mechanical Keyboard    | $75.00     | 30        
4     | false    | SKU-HUB-404  | USB-C Hub              | $34.99     | 0         
5     | true     | SKU-MON-505  | Gaming Monitor         | $249.99    | 20        

========== 3. UPDATING PRODUCT (ID = 1) ==========
Product ID 1 updated successfully.
...

========== 4. DELETING PRODUCT (ID = 5) ==========
Product ID 5 deleted successfully.
```

---

## License
MIT License. Feel free to use this as a reference or learning template.

