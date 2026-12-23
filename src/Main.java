public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Sardar", "KZ-12345");
        Driver driver2 = new Driver("Dayana", "KZ-67890");

        Car car = new Car("Toyota", 2023, 4, "Petrol");
        Motorcycle bike = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 4);

        car.setDriver(driver1);
        bike.setDriver(driver1); // One driver associated with multiple vehicles (aggregation)
        truck.setDriver(driver2);

        Vehicle[] vehicles = {car, bike, truck};

        for (Vehicle v : vehicles) {
            v.startEngine();
            v.displayInfo();
            if (v.getDriver() != null) {
                v.getDriver().displayDriverInfo();
            } else {
                System.out.println("Driver: Not assigned");
            }
            v.stopEngine();
            System.out.println("-------------------------");
        }
    }
}