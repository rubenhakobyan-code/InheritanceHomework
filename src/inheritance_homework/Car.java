package inheritance_homework;

public class Car {
    private int passengerCount;
    private char engineType;

    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount < 2) {
            System.out.println("passengerCount can't be less than 2");
            return;
        }
        this.passengerCount = passengerCount;
    }

    public char getEngineType() {
        return engineType;
    }

    public void setEngineType(char engineType) {
        if ((engineType >= 'a' && engineType <= 'z') || (engineType >= 'A' && engineType <= 'Z')) {
            this.engineType = engineType;
        } else {
            System.out.println("engineType must be one letter (a-z, A-Z)");
        }
    }
}
