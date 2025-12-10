// Concrete Class: Truck
class Truck extends Vehicle implements IHaulCargo {
    public Truck(String model, int maxSpeed) {
        super(model, maxSpeed);
    }


    @Override
    public String startEngine() {
        return "Truck engine started with a heavy-duty ignition.";
    }


    @Override
    public String stopEngine() {
        return "Truck engine shut down with air brakes hiss.";
    }


    @Override
    public String loadCargo(int weight) {
        return "Loaded " + weight + " kg of cargo.";
    }
}