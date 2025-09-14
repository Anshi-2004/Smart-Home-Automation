import java.util.*;

class SmartDevice {
    private String name;
    private boolean isOn;

    public SmartDevice(String name) {
        this.name = name;
        this.isOn = false;
    }

    public String getName() {
        return name;
    }

    public boolean isOn() {
        return isOn;
    }

    public void turnOn() {
        isOn = true;
        System.out.println(name + " is now ON.");
    }

    public void turnOff() {
        isOn = false;
        System.out.println(name + " is now OFF.");
    }

    public String getStatus() {
        return name + ": " + (isOn ? "ON" : "OFF");
    }
}

class SmartHome {
    private Map<String, SmartDevice> devices = new HashMap<>();

    public void addDevice(String name) {
        if (devices.containsKey(name)) {
            System.out.println("Device already exists.");
        } else {
            devices.put(name, new SmartDevice(name));
            System.out.println("Device " + name + " added.");
        }
    }

    public void controlDevice(String name, boolean turnOn) {
        SmartDevice device = devices.get(name);
        if (device != null) {
            if (turnOn) device.turnOn();
            else device.turnOff();
        } else {
            System.out.println("Device not found.");
        }
    }

    public void listDevices() {
        if (devices.isEmpty()) {
            System.out.println("No devices added yet.");
        } else {
            for (SmartDevice device : devices.values()) {
                System.out.println(device.getStatus());
            }
        }
    }
}

public class SmartHomeAutomation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SmartHome home = new SmartHome();
        int choice;

        do {
            System.out.println("\n--- Smart Home Automation ---");
            System.out.println("1. Add Device");
            System.out.println("2. Turn ON a Device");
            System.out.println("3. Turn OFF a Device");
            System.out.println("4. Show Device Status");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            String name;

            switch (choice) {
                case 1:
                    System.out.print("Enter device name to add: ");
                    name = scanner.nextLine();
                    home.addDevice(name);
                    break;

                case 2:
                    System.out.print("Enter device name to turn ON: ");
                    name = scanner.nextLine();
                    home.controlDevice(name, true);
                    break;

                case 3:
                    System.out.print("Enter device name to turn OFF: ");
                    name = scanner.nextLine();
                    home.controlDevice(name, false);
                    break;

                case 4:
                    home.listDevices();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }

        } while (choice != 5);

        scanner.close();
    }
}
