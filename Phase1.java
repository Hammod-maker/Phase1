
package phase1;

import java.util.Scanner;

public class Phase1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== Phase 1 =====");
        System.out.println("1. Default computer");
        System.out.println("2. New computer");
        System.out.print("Choose: ");

        int option = readInt(input);

        while (option != 1 && option != 2) {
            System.out.println("Invalid option.");
            option = readInt(input);
        }

        String name;
        CPU cpu;
        RAM ram;
        Storage storage;

        if (option == 1) {

            name = "My PC";
            cpu = new CPU("AMD Ryzen 5", 6, 3.9);
            ram = new RAM(8);
            storage = new Storage("HDD", 1000);

        } else {

            System.out.print("Computer name: ");
            name = input.nextLine();

            System.out.print("CPU model: ");
            String model = input.nextLine();

            System.out.print("CPU cores: ");
            int cores = readInt(input);

            while (cores <= 0) {
                System.out.println("Wrong input.");
                cores = readInt(input);
            }

            System.out.print("CPU speed: ");
            double speed = readDouble(input);

            while (speed <= 0) {
                System.out.println("Wrong input.");
                speed = readDouble(input);
            }

            System.out.print("RAM size: ");
            int ramSize = readInt(input);

            while (ramSize <= 0) {
                System.out.println("Wrong input.");
                ramSize = readInt(input);
            }

            System.out.print("Storage type: ");
            String device = input.nextLine();

            System.out.print("Storage size: ");
            int storageSize = readInt(input);

            while (storageSize <= 0) {
                System.out.println("Wrong input.");
                storageSize = readInt(input);
            }

            cpu = new CPU(model, cores, speed);
            ram = new RAM(ramSize);
            storage = new Storage(device, storageSize);
        }

        Computer pc = new Computer(name, cpu, ram, storage);

        int choice = -1;

        while (choice != 0) {

            System.out.println("\n===== Menu =====");
            System.out.println("1. Power on");
            System.out.println("2. Shut down");
            System.out.println("3. Computer information");
            System.out.println("4. RAM information");
            System.out.println("5. Allocate RAM");
            System.out.println("6. Release RAM");
            System.out.println("7. Storage information");
            System.out.println("8. Store data");
            System.out.println("9. Remove data");
            System.out.println("10. Power status");
            System.out.println("11. CPU information");
            System.out.println("12. Reset CPU");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = readInt(input);

            if (choice == 1) {

                pc.powerOn();
                System.out.println("Computer is ON.");

            } else if (choice == 2) {

                pc.shutDown();
                System.out.println("Computer is OFF.");

            } else if (choice == 3) {

                pc.displaySpecifications();

            } else if (choice == 4) {

                pc.getRam().displaySpecifications();

            } else if (choice == 5) {

                System.out.print("RAM amount: ");
                int amount = readInt(input);

                if (pc.getRam().allocateMemory(amount))
                    System.out.println("Done.");
                else
                    System.out.println("Wrong amount.");

            } else if (choice == 6) {

                System.out.print("RAM amount: ");
                int amount = readInt(input);

                if (pc.getRam().releaseMemory(amount))
                    System.out.println("Done.");
                else
                    System.out.println("Wrong amount.");

            } else if (choice == 7) {

                pc.getStorage().displaySpecifications();

            } else if (choice == 8) {

                System.out.print("Data size: ");
                int amount = readInt(input);

                if (pc.getStorage().storeData(amount))
                    System.out.println("Data stored.");
                else
                    System.out.println("Wrong amount.");

            } else if (choice == 9) {

                System.out.print("Data size: ");
                int amount = readInt(input);

                if (pc.getStorage().removeData(amount))
                    System.out.println("Data removed.");
                else
                    System.out.println("Wrong amount.");

            } else if (choice == 10) {

                pc.displayPowerStatus();

            } else if (choice == 11) {

                pc.getCpu().displaySpecifications();

            } else if (choice == 12) {

                pc.getCpu().resetRegisters();
                System.out.println("Done.");

            } else if (choice != 0) {

                System.out.println("Invalid option.");
            }
        }

        System.out.println("Goodbye.");
        input.close();
    }

    private static int readInt(Scanner input) {

        while (!input.hasNextInt()) {
            System.out.println("Wrong input.");
            input.nextLine();
        }

        int number = input.nextInt();
        input.nextLine();

        return number;
    }

    private static double readDouble(Scanner input) {

        while (!input.hasNextDouble()) {
            System.out.println("Wrong input.");
            input.nextLine();
        }

        double number = input.nextDouble();
        input.nextLine();

        return number;
    }
}
