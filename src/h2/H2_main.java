package h2;

import java.util.ArrayList;

public class H2_main {
    public static void main(String[] args) {
        Bus busA = new Bus();
        Bus busB = new Bus();

        Passenger anna = new Passenger("Anna", 2, true);
        Passenger ben = new Passenger("Ben", 1, false);
        Passenger clara = new Passenger("Clara", 3, true);

        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        busA.nextStop();

        ArrayList<Passenger> removed = busA.findPassengersWithoutTickets();
        System.out.println(removed);

        busA.transferPassengers(busB, new String[]{"Anna", "Clara"});
    }
}
