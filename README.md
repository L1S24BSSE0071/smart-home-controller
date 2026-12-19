# Smart Home Controller

[![CI](https://github.com/L1S24BSSE0071/smart-home-controller/actions/workflows/ci.yml/badge.svg)](https://github.com/L1S24BSSE0071/smart-home-controller/actions/workflows/ci.yml)
![Java 8+](https://img.shields.io/badge/java-8%2B-orange)
![License: MIT](https://img.shields.io/badge/license-MIT-green)

A Java console application that simulates a smart home environment. Users manage and control various smart devices using object-oriented programming (OOP) principles, with data persistence so the state of devices can be saved to a file and reloaded later.

## Features

- **Device management** — add or remove multiple types of smart devices dynamically.
- **Device control** — individual control logic for each device type (e.g. dimming lights, setting thermostat temperature).
- **Polymorphism** — different devices are treated uniformly while executing their specific behaviours.
- **Data persistence** — Java serialization (`Serializable`) saves the state of all devices to `devices.txt` and reloads them later.
- **Interactive menu** — a user-friendly command-line interface.

## Supported devices

All device types inherit from the abstract `Device` class:

| Device | Controls |
| --- | --- |
| `SmartLight` | Toggle power, adjust brightness (0–100%) |
| `SmartFan` | Toggle power, adjust speed (0–3) |
| `SmartThermostat` | Toggle power, set temperature (°C) |
| `SmartDoorLock` | Lock/unlock and power control |

## OOP concepts demonstrated

- **Abstraction** — the `Device` class defines the blueprint (`turnOn`, `turnOff`, `controlDevice`) without implementing specific details.
- **Inheritance** — specific devices extend `Device` to inherit common properties (`name`, `isOn`).
- **Polymorphism** — an `ArrayList<Device>` holds different device types, and the correct `controlDevice()` method is called at runtime.
- **Encapsulation** — device properties (like `brightness` or `temperature`) are private and accessed via methods.
- **File I/O** — `ObjectOutputStream` and `ObjectInputStream` handle saving and loading state.

## Project structure

The whole program lives in a single source file:

```
src/
└── Project.java
    ├── Device              # Abstract base class (Serializable)
    ├── SmartLight          # Light implementation
    ├── SmartFan            # Fan implementation
    ├── SmartThermostat     # Thermostat implementation
    ├── SmartDoorLock       # Door lock implementation
    ├── DeviceFileManager   # Saving/loading logic
    └── SmartHomeController # Main class: menu and entry point
```

## How to run

### Prerequisites

- Java Development Kit (JDK) 8 or higher.

### Compile and run

```bash
git clone https://github.com/L1S24BSSE0071/smart-home-controller.git
cd smart-home-controller
javac -d out src/*.java
java -cp out SmartHomeController
```

On Windows, the same commands work in PowerShell or Command Prompt.

## Usage

On startup the app attempts to load previously saved devices, then shows the main menu:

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

1. Select **Add Device** to add a new device (e.g. a "Living Room Light").
2. Select **Control Device** to control it — prompts depend on the device type (e.g. "Set Brightness").
3. Select **Save Devices** before exiting to save your configuration to `devices.txt`.
4. Next run, the system automatically attempts to load your saved devices.

## License

This project is licensed under the [MIT License](LICENSE).
