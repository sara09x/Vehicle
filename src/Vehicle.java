// Abstract Class: Vehicle
abstract class Vehicle {
    protected String model;
    protected int maxSpeed;


    public Vehicle(String model, int maxSpeed) {
        this.model = model;
        this.maxSpeed = maxSpeed;
    }


    public abstract String startEngine();
    public abstract String stopEngine();


    public String displayInfo() {
        return "Model: " + model + ", Max Speed: " + maxSpeed + " km/h";
    }
}