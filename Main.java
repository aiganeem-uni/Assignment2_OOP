class Main {
    public static void main(String[] args) {
        Car car = new Car("mazda", 2007, 5, "diesel");
        Truck truck1 =new Truck("Volvo", 2017, 15, 7);
        Truck truck2=new Truck("Volvo", 2014, 2, 6);
        Motorcycle motorcycle= new Motorcycle ("Toyota", 2020, true);
        Driver aiganeem = new Driver("Aiganym", "KZ028EKB14");
        Driver driver= new Driver( "Harry", "GBTE44ANT");
        car.setDriver(aiganeem);
        truck2.setDriver(aiganeem);
        //one driver for two vehicles
        truck1.setDriver(driver);
        //no driver for motorcycle
        Vehicle[] vehicles={car, truck1, motorcycle, truck2};
        for (int i =0; i<vehicles.length; i++){
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            System.out.println("-------------");
        }
    }
}
