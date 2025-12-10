// Example Usage
class Main {
    public static void main(String[] args) {
        Car car = new Car("Sedan X", 180);
        Truck truck = new Truck("Hauler 3000", 120);


        System.out.println(car.displayInfo());
        System.out.println(car.startEngine());


        System.out.println(truck.displayInfo());
        System.out.println(truck.startEngine());
        System.out.println(truck.loadCargo(500));
    }
}