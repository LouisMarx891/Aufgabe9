package h2;

public class H2_main {

    public static void main(String[] args) {
        Bus busA = new Bus();
        Bus busB = new Bus();

        Passenger anna = new Passenger("Anna", 2, true);
        Passenger ben = new Passenger("Ben", 3, true);
        Passenger clara = new Passenger("Clara", 1, false);

        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        System.out.println("Bus A gestartet");

        busA.nextStop();

        System.out.println("Nach erstem Halt");

        busA.findPassengersWithoutTickets();

        System.out.println("Nach Ticketkontrolle");

        String[] transfer = {"Anna", "Clara"};
        busA.transferPassengers(busB, transfer);

        System.out.println("Umsteigen abgeschlossen");
    } }
