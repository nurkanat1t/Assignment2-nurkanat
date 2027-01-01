
public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public double getCapacity() {
        return capacity;
    }

    public int getNumAxles() {
        return numAxles;
    }

    public void startEngine() {
        System.out.println("Truck diesel engine started: " + brand);
    }

    public void stopEngine() {
        System.out.println("Truck diesel engine stopped: " + brand);
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck | Capacity: " + capacity + " tons | Axles: " + numAxles);
    }
}