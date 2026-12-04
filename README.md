# Smart Home Device Controller

A Java-based Smart Home Device Controller that allows users to manage multiple smart home devices through a common interface.

This project demonstrates important Core Java and Object-Oriented Programming (OOP) concepts using two devices: SmartLight and SmartThermostat.

---

## Project Overview

The Smart Home Device Controller provides a common interface to control different smart devices.

Users can:
- Turn devices ON and OFF.
- Check the current device status.
- Adjust smart light brightness.
- Change thermostat temperature.
- Reset a device using a default interface method.

## Technologies Used

- **Programming Language:** Java
- **Concepts:** Object-Oriented Programming (OOP)
- **IDE:** Visual Studio Code
- **Version Control:** Git
- **Repository Hosting:** GitHub

## Project Structure

```text
Smart-Home-Device-Controller/
│
├── src/
│   ├── SmartDevice.java
│   ├── SmartLight.java
│   ├── SmartThermostat.java
│   └── Main.java
│
├── README.md
└── .gitignore
```

**Note:** The `out/` folder contains compiled Java files and is excluded from GitHub using `.gitignore`.

---

## Features

- Common interface for multiple smart home devices.
- Turn smart devices ON and OFF.
- Display current device status.
- Control light brightness from 0% to 100%.
- Adjust thermostat temperature.
- Reset devices using a default interface method.
- Initialize device properties using constructors.
- Implement device-specific methods using method overriding.

---

## Device Details

### 1. SmartDevice (Interface)

The `SmartDevice` interface provides a common structure for all smart devices.

**Abstract Methods:**
- `turnOn()` – Turns the device ON.
- `turnOff()` – Turns the device OFF.
- `getStatus()` – Returns the current device status.

**Default Method:**
- `reset()` – Displays a reset message and turns the device OFF.

### 2. SmartLight (Class)

The SmartLight class implements the SmartDevice interface.

**Fields:**
- `isOn` – Stores the current ON/OFF status.
- `brightness` – Stores the brightness level.

**Default Values:**
- Status: OFF
- Brightness: 50%

**Additional Method:**
- `setBrightness(int level)` – Updates brightness if the value is between 0 and 100.

### 3. SmartThermostat (Class)

The SmartThermostat class implements the SmartDevice interface.

**Fields:**
- `isOn` – Stores the current ON/OFF status.
- `temperature` – Stores the temperature in Celsius.

**Default Values:**
- Status: OFF
- Temperature: 22.0°C

**Additional Method:**
- `setTemperature(double temp)` – Updates the thermostat temperature.

### 4. Main (Class)

The Main class is the entry point of the application.

It:
- Creates SmartLight and SmartThermostat objects.
- Tests device ON/OFF operations.
- Changes brightness and temperature.
- Displays device information.
- Calls the reset method and displays the updated status.

---

## Java Concepts Used

| Concept | Description |
|---|---|
| Interface | Defines a common structure for smart devices. |
| Abstraction | Hides implementation details. |
| Default Method | Provides a method implementation inside an interface. |
| Encapsulation | Protects data using private fields. |
| Constructor | Initializes object properties. |
| Method Overriding | Implements interface methods in classes. |
| Objects | Represents individual smart devices. |

---

## Installation and Execution

### Prerequisites

- Java JDK 8 or above.
- Visual Studio Code or any Java IDE.
- Git installed on your system.

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/Smart-Home-Device-Controller.git
```

### Step 2: Open the Project Folder

```bash
cd Smart-Home-Device-Controller
```

### Step 3: Create the Output Folder

**Windows PowerShell:**

```powershell
New-Item -ItemType Directory -Force out
```

### Step 4: Compile Java Files

```powershell
javac -d out src/*.java
```

### Step 5: Run the Application

```powershell
java -cp out Main
```

---

## Sample Output

```text
===== SMART LIGHT =====
Light is OFF
Light is ON at 80% brightness
Light is OFF

===== SMART THERMOSTAT =====
Thermostat is OFF
Thermostat is ON, set to 24.5°C

===== RESET DEVICE =====
Resetting device to factory defaults...
Thermostat is OFF
```

---

## Learning Outcomes

Through this project, I learned:

- How to create and implement Java interfaces.
- Difference between abstract and default methods.
- How to apply abstraction and encapsulation.
- How to override interface methods.
- How to create and manage multiple objects.
- How to compile and execute Java programs.
- How to manage and upload projects using Git and GitHub.

---

## Future Enhancements

- Add more smart devices such as smart fans and smart door locks.
- Implement a menu-driven control system.
- Allow users to control devices through keyboard input.
- Develop a graphical user interface (GUI).
- Integrate real IoT smart home devices.

---

## Author

**Vikas Malviya**

GitHub: https://github.com/malvii-vikas-06

---

## Project Purpose

This project was developed for learning and practising Core Java, interfaces, abstraction, and Object-Oriented Programming concepts.

**If you find this project useful, consider giving the repository a star!**