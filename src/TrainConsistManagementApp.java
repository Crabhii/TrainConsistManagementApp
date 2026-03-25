import java.util.ArrayList;

class Coach {

    String coachId;
    String type;
    int capacity;

    Coach(String coachId, String type, int capacity) {
        this.coachId = coachId;
        this.type = type;
        this.capacity = capacity;
    }
}

public class TrainConsistManagementApp {

    static ArrayList<Coach> trainConsist = new ArrayList<>();

    public static void main(String[] args) {

        initializeTrain();

        addPassengerBogies();   // UC2

        displayConsistSummary();
    }

    // UC1 — Initialize Train
    static void initializeTrain() {

        trainConsist.add(new Coach("E1", "Engine", 0));
        trainConsist.add(new Coach("G1", "General", 90));

        System.out.println("Base Train Initialized\n");
    }

    // UC2 — Add Passenger Bogies
    static void addPassengerBogies() {

        trainConsist.add(new Coach("S1", "Sleeper", 72));
        trainConsist.add(new Coach("S2", "Sleeper", 72));
        trainConsist.add(new Coach("A1", "AC", 48));

        System.out.println("Passenger Bogies Added Successfully\n");
    }

    // Display Summary
    static void displayConsistSummary() {

        System.out.println("===== TRAIN CONSIST SUMMARY =====");

        for (Coach c : trainConsist) {
            System.out.println(
                    "Coach ID: " + c.coachId +
                            " | Type: " + c.type +
                            " | Capacity: " + c.capacity
            );
        }

        System.out.println("\nTotal Coaches: " + trainConsist.size());
    }
}