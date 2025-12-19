package h2;

public class H2_main {
    public static void main(String[] args) {

        Bus busA = new Bus();
        Bus busB = new Bus();

        Passenger anna = new Passenger("Anna", 2, true);
        Passenger ben = new Passenger("Ben", 2, true);
        Passenger clara = new Passenger("Clara", 2, true);

        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        System.out.println("Vor dem Umstieg:");
        System.out.print("Bus A: ");
        printBus(busA);
        System.out.print("Bus B: ");
        printBus(busB);

        String[] passengerNames = {"Anna", "Clara"};
        busA.transferPassengers(busB, passengerNames);

        System.out.println("Nach dem Umstieg:");
        System.out.print("Bus A: ");
        printBus(busA);
        System.out.print("Bus B: ");
        printBus(busB);
    }

    public static void printBus(Bus bus) {
        if (bus.passengers.size() == 0) {
            System.out.println("leer");
            return;
        }

        for (int i = 0; i < bus.passengers.size(); i++) {
            System.out.print(bus.passengers.get(i).name);
            if (i < bus.passengers.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
