public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;
    protected Vehicle(String brand, int year) {
        this.brand = (brand == null) ? "Unknown" : brand;
        this.year = year;
    }
    public abstract void startEngine();
    public abstract void stopEngine();
    void setDriver(Driver driver) {
        this.driver = driver;
    }
    public void displayInfo(){
        System.out.println(brand + " (" + year + ")");
        if(driver==null){
            System.out.println("There is no driver assigned.");
        }
        else {
            driver.displayDriverInfo();
        }
    }
}
