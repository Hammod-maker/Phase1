
package phase1;

public class Computer {

    private String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {

        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.poweredOn = false;
    }

    public String getName() {
        return name;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public void powerOn() {
        poweredOn = true;
    }

    public void shutDown() {
        poweredOn = false;
    }

    public void displayPowerStatus() {

        if (poweredOn)
            System.out.println("Power: ON");
        else
            System.out.println("Power: OFF");
    }

    public void displaySpecifications() {

        System.out.println("\n===== Computer =====");
        System.out.println("Name: " + name);

        displayPowerStatus();

        cpu.displaySpecifications();
        ram.displaySpecifications();
        storage.displaySpecifications();
    }
}
