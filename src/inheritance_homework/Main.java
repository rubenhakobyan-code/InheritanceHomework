package inheritance_homework;

public class Main {
    public static void main(String[] args) {
        System.out.println("1.");
        Child child = new Child();
        child.showMessage();

        System.out.println("2.");
        SubClass sub = new SubClass();
        sub.printMessages();

        System.out.println("3.");
        Truck truck1 = new Truck(2, 'D');
        System.out.println("Passengers: " + truck1.getPassengerCount()
                + ", engine: " + truck1.getEngineType()
                + ", capacity: " + truck1.getCapacity());

        Truck truck2 = new Truck(3, 'e', 5000);
        System.out.println("Passengers: " + truck2.getPassengerCount()
                + ", engine: " + truck2.getEngineType()
                + ", capacity: " + truck2.getCapacity());

        truck2.setPassengerCount(1);
        truck2.setEngineType('5');
    }
}
