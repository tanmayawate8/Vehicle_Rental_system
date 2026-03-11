# Vehicle Rental System (Java AWT + JDBC)

A simple **Vehicle Rental System** developed using **Java AWT for GUI** and **JDBC for database connectivity**.
This project allows users to select a vehicle, enter rental details, and calculate the total rental amount while storing the data in a database.

## 🚗 Features

* User-friendly GUI using **Java AWT**
* Vehicle list loaded dynamically from database
* Select vehicle from dropdown
* Enter number of rental days
* Automatic **total rent calculation**
* Store customer rental details in database
* Update vehicle status to **Rented**

## 🛠 Technologies Used

* **Java**
* **Java AWT**
* **JDBC**
* **MySQL Database**

## 📂 Project Structure

```
VehicleRentalSystem
│
├── VehicleRental.java        # Main GUI application
├── DBConnection.java         # Database connection class
└── Database.sql              # SQL file for database tables
```

## 🗄 Database Tables

### 1. Vehicles Table

```sql
CREATE TABLE vehicles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    rent INT,
    status VARCHAR(20)
);
```

### 2. Customers Table

```sql
CREATE TABLE customers (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    vehicle_id INT,
    days INT,
    total INT
);
```

## ⚙️ How It Works

1. Application loads vehicle data from the **vehicles table**.
2. User enters:

   * Customer name
   * Number of rental days
3. User selects a vehicle from the dropdown list.
4. System calculates:

```
Total Amount = Rent per day × Number of days
```

5. Customer details are saved in the **customers table**.
6. Vehicle status is updated to **Rented**.

## ▶️ How to Run

1. Install **Java JDK**.
2. Install **MySQL**.
3. Create the database and tables.
4. Update database credentials in `DBConnection.java`.

Example:

```java
Connection con = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/vehicle_rental",
"root",
"password"
);
```

5. Compile the program

```
javac VehicleRental.java
```

6. Run the program

```
java VehicleRental
```

## 📌 Example Vehicles Data

```sql
INSERT INTO vehicles(name, rent, status) VALUES
('Bike', 300, 'Available'),
('Scooter', 250, 'Available'),
('Car', 1200, 'Available');
```

## 📷 Output

The application window allows users to:

* Enter customer name
* Select vehicle
* Enter number of days
* View total rent after booking

## 📄 License

This project is created for **educational purposes (Java Mini Project)**.
