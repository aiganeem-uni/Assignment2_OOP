import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Car car1 = new Car("mazda", 2007, 5, "diesel");
        Truck trucktor=new Truck("Volvo", 2017, 15, 7);
        Motorcycle motomoto= new Motorcycle ("Toyota", 2020, true);
        Driver aiganeem = new Driver("Aiganym", "KZ028EKB14");
        Driver noname= new Driver( "Harry", "GBTE44ANT");
        car1.setDriver(aiganeem);
        trucktor.setDriver(noname);
        Vehicle[] vehicles={car1, trucktor, motomoto};
        for (int i =0; i<vehicles.length; i++){
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            System.out.println("-------------");
        }
        sc.close();
    }
}