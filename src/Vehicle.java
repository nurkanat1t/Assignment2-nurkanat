

public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year){
        this.brand = (brand != null && !brand.isBlank()) ? brand : "Unknown";
        this.year = year;
    }
    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo(){
        System.out.println("brand: " + this.brand + "| year: "  + this.year);
    }
    public Driver getDriver(){
        return driver;
    }
    public void setDriver(Driver driver){
        this.driver = driver;
    }
    void displayAssignedDriver(){
        if (driver != null){
            driver.displayDriverInfo();
        } else{
            System.out.println("Driver isnull");
        }
    }
}
