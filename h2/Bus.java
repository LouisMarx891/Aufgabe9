package h2;

import java.util.ArrayList;

public class Bus {

    private ArrayList<Passenger> passengers;

    public Bus() {
        passengers = new ArrayList<>();
    }

    // Passagier steigt ein
    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    // Passagiere steigen ggf. aus
    private void exitBus() {
        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);
            if (p.getVisited() == p.getPlanned()) {
                passengers.remove(i);
                i--; // wichtig wegen Verschiebung der Indizes
            }
        }
    }

    // nächste Haltestelle mit zusteigenden Passagieren
    public void nextStop(Passenger[] boarding) {
        for (Passenger p : passengers) {
            p.visitNextStop();
        }

        exitBus();

        for (Passenger p : boarding) {
            passengers.add(p);
        }
    }

    // überladene Methode ohne neue Passagiere
    public void nextStop() {
        for (Passenger p : passengers) {
            p.visitNextStop();
        }

        exitBus();
    }

    // entfernt Passagiere ohne Ticket
    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> removed = new ArrayList<>();

        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);
            if (!p.hasTicket()) {
                removed.add(p);
                passengers.remove(i);
                i--;
            }
        }

        return removed;
    }

    // Umsteigen in einen anderen Bus
    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);

            for (String name : passengerNames) {
                if (p.getName().equals(name)) {
                    otherBus.enterBus(p);
                    passengers.remove(i);
                    i--;
                    break;
                }
            }
        }
    }
}

