public class Main {
    public static void main(String[] args) {

        Vehicle car = new Car("Toyota Camry", 2023, 4, "Gasoline");
        Vehicle motorcycle = new Motorcycle("Honda CB500F", 2022, false);
        Vehicle truck = new Truck("Volvo", 2021, 25.5, 4);

        Driver driver1 = new Driver("Aidos Serikbay", "KZ-482910");
        Driver driver2 = new Driver("Arman Bekov", "KZ-739204");

        car.setDriver(driver1);
        motorcycle.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle unassignedTruck = new Truck(null, 2020, 12.0, 2);
        Vehicle[] vehicles = { car, motorcycle, truck, unassignedTruck };

        for (int i = 0; i < vehicles.length; i++) {
            Vehicle vehicle = vehicles[i];
            System.out.println("=== Vehicle #" + (i + 1) + " ===");

            if (vehicle == null) {
                System.out.println("No vehicle object at this index.");
                System.out.println();
                continue;
            }

            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayAssignedDriver();
            System.out.println();
        }
    }
}