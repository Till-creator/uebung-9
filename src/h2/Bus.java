package h2;

import java.util.ArrayList;
import java.util.HashSet;

public class Bus {
    private ArrayList<Passenger> passengers;

    public Bus() {
        passengers = new ArrayList<>();
    }

    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    private void exitBus() {
        for (int i = passengers.size() - 1; i >= 0; i--) {
            if (passengers.get(i).shouldExit()) {
                passengers.remove(i);
            }
        }
    }

    public void nextStop(Passenger[] boarding) {
        for (Passenger p : passengers) {
            p.visitNextStop();
        }

        exitBus();

        if (boarding != null) {
            for (Passenger p : boarding) {
                if (p != null) {
                    passengers.add(p);
                }
            }
        }
    }

    public void nextStop() {
        nextStop(new Passenger[0]);
    }

    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> removed = new ArrayList<>();
        int i = 0;
        while (i < passengers.size()) {
            Passenger p = passengers.get(i);
            if (!p.hasTicket()) {
                removed.add(p);
                passengers.remove(i);
            } else {
                i++;
            }
        }
        return removed;
    }

    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        if (otherBus == null || passengerNames == null) return;

        HashSet<String> names = new HashSet<>();
        for (String n : passengerNames) {
            if (n != null) names.add(n);
        }

        ArrayList<Passenger> toMove = new ArrayList<>();
        int i = 0;
        while (i < passengers.size()) {
            Passenger p = passengers.get(i);
            if (names.contains(p.getName())) {
                toMove.add(p);
                passengers.remove(i);
            } else {
                i++;
            }
        }

        for (Passenger p : toMove) {
            otherBus.enterBus(p);
        }
    }
}
