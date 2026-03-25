import java.util.ArrayList;
import java.util.HashSet;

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
    static HashSet<String> uniqueCoachIds = new HashSet<>();

    public static void main(String[] args) {

        initializeTrain();

        addPassengerBogies();

        trackUniqueBogies();   // UC3

        displayConsistSummary();
    }

    // UC1 — Initialize Train
    static void initializeTrain() {

        addCoach(new Coach("E1", "Engine", 0));
        addCoach(new Coach("G1", "General", 90));

        System.out.println("Base Train Initialized\n");
    }

    // UC2 — Add Passenger Bogies
    static void addPassengerBogies() {

        addCoach(new Coach("S1", "Sleeper", 72));
        addCoach(new Coach("S2", "Sleeper", 72));
        addCoach(new Coach("A1", "AC", 48));

        System.out.println("Passenger Bogies Added Successfully\n");
    }

    // UC3 — Track Unique Bogie IDs
    static void trackUniqueBogies() {

        System.out.println("Attempting to Add Duplicate Bogie...");

        addCoach(new Coach("S1", "Sleeper", 72)); // Duplicate test
    }

    // Core Method — Enforces Uniqueness
    static void addCoach(Coach coach) {

        if (uniqueCoachIds.contains(coach.coachId)) {
            System.out.println("Duplicate Bogie ID Detected: " + coach.coachId);
            return;
        }

        trainConsist.add(coach);
        uniqueCoachIds.add(coach.coachId);
    }

    // Display Summary
    static void displayConsistSummary() {

        System.out.println("\n===== TRAIN CONSIST SUMMARY =====");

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