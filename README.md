# Smart Home Controller System 🏠

A Java-based console application that simulates a Smart Home environment. This system allows users to manage and control various smart devices using Object-Oriented Programming (OOP) principles. It features data persistence, allowing the state of devices to be saved and loaded from a file.



## 🚀 Features

* **Device Management:** Add or remove multiple types of smart devices dynamically.
* **Device Control:** Individual control logic for each device type (e.g., dimming lights, setting thermostat temperature).
* **Polymorphism:** Treats different devices uniformly while executing specific behaviors.
* **Data Persistence:** Uses Java Serialization (`Serializable`) to save the state of all devices to a file (`devices.txt`) and reload them later.
* **Interactive Menu:** User-friendly command-line interface.

## 📱 Supported Devices

The system currently supports the following device types, all inheriting from the abstract `Device` class:

1.  **SmartLight:** Toggle power and adjust brightness (0-100%).
2.  **SmartFan:** Toggle power and adjust speed (0-3).
3.  **SmartThermostat:** Toggle power and set specific temperature (°C).
4.  **SmartDoorLock:** Lock/Unlock mechanisms and power control.

## 🛠️ Technical Implementation

This project demonstrates core Java and OOP concepts:

-   **Abstraction:** The `Device` class defines the blueprint (`turnOn`, `turnOff`, `controlDevice`) without implementing specific details.
-   **Inheritance:** Specific devices extend the base `Device` class to inherit common properties (`name`, `isOn`).
-   **Polymorphism:** The `ArrayList<Device>` collection holds different device types, and the correct `controlDevice()` method is called at runtime.
-   **Encapsulation:** Device properties (like `brightness` or `temperature`) are private and accessed via methods.
-   **File I/O:** Uses `ObjectOutputStream` and `ObjectInputStream` for saving state.

## 📂 Project Structure

```text
src/
├── SmartHomeController.java    # Main class containing the entry point (main method)
├── Device.java                 # Abstract base class (Serializable)
├── SmartLight.java             # Concrete implementation for Lights
├── SmartFan.java               # Concrete implementation for Fans
├── SmartThermostat.java        # Concrete implementation for Thermostats
├── SmartDoorLock.java          # Concrete implementation for Door Locks
└── DeviceFileManager.java      # Handles saving and loading logic
```

## 💻 How to Run

1.  **Prerequisites:** Ensure you have Java Development Kit (JDK) installed.

2.  **Compilation:** Open your terminal or command prompt and navigate to the folder containing the file.

```bash
javac project.java
```
## 🎮 Usage Guide

Upon running the application, you will see the main menu:

```
*===* SMART HOME CONTROLLER *===*
1. Add Device
2. Remove Device
3. Control Device
4. Display All Devices
5. Save Devices
6. Load Devices
7. Exit
```
1.  Select Option 1 to add a new device (e.g., a "Living Room Light").
2.  Select Option 3 to control it. You will be prompted with specific options based on the device type (e.g., "Set Brightness").
3.  Select Option 5 before exiting to save your configuration to `devices.txt`.
4.  Next time you run the app, the system will automatically attempt to load your saved devices.
