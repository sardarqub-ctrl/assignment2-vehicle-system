# Vehicle Management System (Assignment 2)

## A. Project Overview
The Vehicle Management System is a Java console application demonstrating core Object-Oriented Programming (OOP) principles:
- **Abstraction:** An abstract superclass `Vehicle` defines the contract (`startEngine()` and `stopEngine()`) for all vehicles.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle` and reuse its fields and `displayInfo()` method while overriding engine behavior.
- **Composition & Aggregation:** Each `Vehicle` holds a reference to a `Driver` object, and a single `Driver` can be assigned to multiple vehicles.

## B. Class Hierarchy
- **`Vehicle` (Abstract Superclass):** Contains `protected` fields (`brand`, `year`), a `private` `driver` field, a constructor, abstract methods `startEngine()` / `stopEngine()`, and concrete method `displayInfo()`.
- **`Car` (Subclass):** Adds `doors` and `fuelType`; overrides engine methods.
- **`Motorcycle` (Subclass):** Adds `hasSidecar`; overrides engine methods.
- **`Truck` (Subclass):** Adds `capacity` and `numAxles`; overrides engine methods.
- **`Driver`:** Stores `name` and `licenseNumber` with `displayDriverInfo()`.

### Access Modifiers Used
- `protected` for `brand` and `year` in `Vehicle` so subclasses can directly access them.
- `private` for subclass-specific fields, `Vehicle.driver`, and `Driver` fields to enforce encapsulation.

## C. Instructions to Compile and Run
```bash
cd src
javac *.java
java Main