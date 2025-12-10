// Concrete Class: Car
class Car extends Vehicle {
    public Car(String model, int maxSpeed) {
        super(model, maxSpeed);
    }


    @Override
    public String startEngine() {
        return "Car engine started with a key.";
    }


    @Override
    public String stopEngine() {
        return "Car engine stopped.";
    }
}