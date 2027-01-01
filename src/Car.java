public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand,int year, int doors, String fuelType){
        super(brand, year);
        this.doors = doors;
        this.fuelType = (fuelType != null && !fuelType.isBlank()) ? fuelType : "Unknown";
    }
    public int getDoors(){
        return doors;
    }
    public String getFuelType(){
        return fuelType;
    }
    public void startEngine() {
        System.out.println("Car engine started: " + brand + " (" + fuelType + ")");
    }

    public void stopEngine() {
        System.out.println("Car engine stopped: " + brand);
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car | Doors: " + doors + " | Fuel: " + fuelType);
    }
}
