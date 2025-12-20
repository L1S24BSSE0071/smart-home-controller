import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

abstract class Device implements Serializable {
    protected String name;
    protected boolean isOn;
    public Device(String name) {
        this.name = name;
        this.isOn = false;
    }
    public void turnOn() {
        isOn = true;
        System.out.println(name + " is now ON.");
    }
    public void turnOff() {
        isOn = false;
        System.out.println(name + " is now OFF.");
    }
    public String getName() {
        return name;
    }
    public boolean isOn() {
        return isOn;
    }
    public abstract void controlDevice(Scanner input);
    public abstract void displayStatus();
}
class SmartLight extends Device {
    private int brightness;
    public SmartLight(String name) {
        super(name);
        this.brightness = 50;
    }
    @Override
    public void controlDevice(Scanner input) {
        System.out.println("1. Turn On  2. Turn Off  3. Set Brightness");
        int choice = input.nextInt();
        if (choice == 1) {
            if (isOn()) {
                System.out.println(getName() + " is Already ON.");
            } else {
                turnOn();
            }
        } else if (choice == 2) {
            if (!isOn()){
                System.out.println(getName() + " is Already OFF.");
            } else {
                turnOff();
            }
        } else if (choice == 3) {
            if (isOn()){
                System.out.print("Enter brightness (0-100): ");
                int b = input.nextInt();
                if (b > 100) {
                    brightness = 100;
                    System.out.println("Brightness set to " + brightness + "%.");
                } else if (b >= 0) {
                    brightness = b;
                    System.out.println("Brightness set to " + brightness + "%.");
                }
            } else {
                System.out.println(getName() + " is Currently OFF.");
            }
        } else {
            System.out.println("Invalid Option!");
        }
    }
    @Override
    public void displayStatus() {
        System.out.println("[SmartLight] " + name + " | Power: " + (isOn ? "ON" : "OFF") + " | Brightness: " + brightness + "%");
    }
}
class SmartFan extends Device {
    private int speed;
    public SmartFan(String name) {
        super(name);
        this.speed = 1;
    }
    @Override
    public void controlDevice(Scanner input) {
        System.out.println("1. Turn On  2. Turn Off  3. Set Speed (0-3)");
        int choice = input.nextInt();
        if (choice == 1) {
            if (isOn()) {
                System.out.println(getName() + " is Already ON.");
            } else {
                turnOn();
            }
        } else if (choice == 2) {
            if (!isOn()) {
                System.out.println(getName() + " is Already OFF.");
            } else {
                turnOff();
            }
        } else if (choice == 3) {
            if (isOn()){
                System.out.print("Enter speed (0-3): ");
                int s = input.nextInt();
                if (s > 3) {
                    speed = 3;
                    System.out.println("Speed set to " + speed);
                } else if (s >= 0) {
                    speed = s;
                    System.out.println("Speed set to " + speed);
                }
            } else {
                System.out.println(getName() + " is Currently OFF.");
            }
        } else {
            System.out.println("Invalid Option!");
        }
    }
    @Override
    public void displayStatus() {
        System.out.println("[SmartFan] " + getName() + " | Power: " + (isOn ? "ON" : "OFF") + " | Speed: " + speed);
    }
}
class SmartThermostat extends Device {
    private double temperature;
    public SmartThermostat(String name) {
        super(name);
        this.temperature = 24.0;
    }
    @Override
    public void controlDevice(Scanner input) {
        System.out.println("1. Turn On  2. Turn Off  3. Set Temperature");
        int choice = input.nextInt();
        if (choice == 1) {
            if (isOn()) {
                System.out.println(getName() + "is Already ON.");
            } else {
                turnOn();
            }
        } else if (choice == 2) {
            if (!isOn()) {
                System.out.println(getName() + "is Already OFF.");
            } else {
                turnOff();
            }
        } else if (choice == 3) {
            if (isOn()) {
                System.out.print("Enter temperature (°C): ");
                temperature = input.nextDouble();
                System.out.println("Temperature set to " + temperature + "°C.");
            } else {
                System.out.println(getName() + " is Currently OFF.");
            }
        } else {
            System.out.println("Invalid Option!");
        }
    }
    @Override
    public void displayStatus() {
        System.out.println("[SmartThermostat] " + getName() + " | Power: " + (isOn ? "ON" : "OFF") + " | Temp: " + temperature + "°C");
    }
}
class SmartDoorLock extends Device {
    private boolean locked;
    public SmartDoorLock(String name) {
        super(name);
        this.locked = true;
    }
    @Override
    public void controlDevice(Scanner input) {
        System.out.println("1. Lock  2. Unlock  3. Toggle Lock 4. Turn On  5. Turn Off");
        int choice = input.nextInt();
        if (choice == 1) {
            if (locked) {
                System.out.println(getName() + " is Already LOCKED.");
            } else {
                locked = true;
                System.out.println(getName() + " is now LOCKED.");
            }
        } else if (choice == 2) {
            if (!locked) {
                System.out.println(getName() + " is Already UNLOCKED.");
            } else {
                locked = false;
                System.out.println(getName() + " is now UNLOCKED.");
            }
        } else if (choice == 3) {
            locked = !locked;
            System.out.println(getName() + " lock status toggled.");
        } else if (choice == 4) {
            if (isOn()) {
                System.out.println(getName() + " is Already ON.");
            } else {
                turnOn();
            }
        } else if (choice == 5) {
            if (!isOn()) {
                System.out.println(getName() + " is Already OFF.");
            } else {
                turnOff();
            }
        } else {
            System.out.println("Invalid Option!");
        }
    }
    @Override
    public void displayStatus() {
        System.out.println("[SmartDoorLock] " + name + " | Power: " + (isOn ? "ON" : "OFF") + " | Locked: " + (locked ? "YES" : "NO"));
    }
}
class DeviceFileManager {
    public static void saveDevices(ArrayList<Device> devices, String filename) {
        try (ObjectOutputStream objectWriter = new ObjectOutputStream(new FileOutputStream(filename))) {
            objectWriter.writeObject(devices);
            System.out.println("Devices Saved Successfully to " + filename);
        } catch (IOException e) {
            System.out.println("Error Saving Devices: " + e.getMessage());
        }
    }
    @SuppressWarnings("unchecked")
    public static ArrayList<Device> loadDevices(String filename) {
        ArrayList<Device> devices = new ArrayList<>();
        try (ObjectInputStream objectReader = new ObjectInputStream(new FileInputStream(filename))) {
            devices = (ArrayList<Device>) objectReader.readObject();
            System.out.println("Devices Loaded from " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("No Saved File Found, Starting with Empty Device List.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error Loading Devices: " + e.getMessage());
        }
        return devices;
    }
}
class SmartHomeController {
    private static final String fileName = "devices.txt";
    private static final Scanner scanner = new Scanner(System.in);
    private static ArrayList<Device> devices = new ArrayList<>();

    public static void main(String[] args) {
        devices = DeviceFileManager.loadDevices(fileName);
        boolean running = true;
        System.out.println("Welcome to Smart Home Controller");
        while (running) {
            System.out.println("\n *===* SMART HOME CONTROLLER *===*");
            System.out.println("1. Add Device");
            System.out.println("2. Remove Device");
            System.out.println("3. Control Device");
            System.out.println("4. Display All Devices");
            System.out.println("5. Save Devices");
            System.out.println("6. Load Devices");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                addDevice();
            } else if (choice == 2) {
                removeDevice();
            } else if (choice == 3) {
                controlDevice();
            } else if (choice == 4) {
                displayDevices();
            } else if (choice == 5) {
                DeviceFileManager.saveDevices(devices, fileName);
            } else if (choice == 6) {
                devices = DeviceFileManager.loadDevices(fileName);
            } else if (choice == 7) {
                System.out.println("Exiting Smart Home Controller. Goodbye!");
                running = false;
            } else {
                System.out.println("Invalid Option!");
            }
        }
    }

    private static void addDevice() {
        System.out.println("Choose Device Type: 1. Light  2. Fan  3. Thermostat  4. Door Lock");
        int type = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Device Name: ");
        String name = scanner.nextLine();

        if (type == 1) {
            devices.add(new SmartLight(name));
            System.out.println("Device Added.");
        } else if (type == 2) {
            devices.add(new SmartFan(name));
            System.out.println("Device Added.");
        } else if (type == 3) {
            devices.add(new SmartThermostat(name));
            System.out.println("Device Added.");
        } else if (type == 4) {
            devices.add(new SmartDoorLock(name));
            System.out.println("Device Added.");
        } else {
            System.out.println("Invalid Device Type!");
        }
    }

    private static void removeDevice() {
        if (devices.isEmpty()) {
            System.out.println("No Devices to Remove.");
            return;
        }
        displayDevices();
        System.out.print("Enter Device Number to Remove: ");
        int index = scanner.nextInt();
        if (index >= 1 && index <= devices.size()) {
            devices.remove(index - 1);
            System.out.println("Device Removed.");
        } else {
            System.out.println("Invalid Index.");
        }
    }

    private static void controlDevice() {
        if (devices.isEmpty()) {
            System.out.println("No Devices to Control.");
            return;
        }
        displayDevices();
        System.out.print("Enter Device Number to Control: ");
        int index = scanner.nextInt();
        if (index >= 1 && index <= devices.size()) {
            devices.get(index - 1).controlDevice(scanner);
        } else {
            System.out.println("Invalid Index.");
        }
    }

    private static void displayDevices() {
        if (devices.isEmpty()) {
            System.out.println("No Devices Added.");
            return;
        }
        int i = 1;
        for (Device d : devices) {
            System.out.print(i++ + ". ");
            d.displayStatus();
        }
    }
}