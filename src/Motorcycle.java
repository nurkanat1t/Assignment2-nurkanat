public class Motorcycle extends Vehicle {
    boolean hasSidecar;

    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    public boolean isHasSidecar() {
        return hasSidecar;
    }

    public void startEngine() {
        System.out.println("Motorcycle engine started: " + brand);
    }


    public void stopEngine() {
        System.out.println("Motorcycle engine stopped: " + brand);
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle | Sidecar: " + (hasSidecar ? "Yes" : "No"));
    }
}