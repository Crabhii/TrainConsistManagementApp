import java.util.*;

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
    static TreeSet<String> orderedCoachIds = new TreeSet<>();
    static LinkedHashSet<String> insertionOrderBogies = new LinkedHashSet<>();

    public static void main(String[] args) {

        initializeTrain();

        addPassengerBogies();

        trackUniqueBogies();

        maintainOrderedBogies();

        preserveInsertionOrder();   // UC5

        displayConsistSummary();
    }

    // UC1
    static void initializeTrain() {

        addCoach(new Coach("E1", "Engine", 0));
        addCoach(new Coach("G1", "General", 90));

        System.out.println("Base Train Initialized\n");
    }

    // UC2
    static void addPassengerBogies() {

        addCoach(new Coach("S1", "Sleeper", 72));
        addCoach(new Coach("S2", "Sleeper", 72));
        addCoach(new Coach("A1", "AC", 48));

        System.out.println("Passenger Bogies Added Successfully\n");
    }

    // UC3
    static void trackUniqueBogies() {

        System.out.println("Attempting Duplicate Insert...");
        addCoach(new Coach("S1", "Sleeper", 72));
    }

    // UC4
    static void maintainOrderedBogies() {

        System.out.println("\n===== SORTED BOGIE IDS =====");

        for (String id : orderedCoachIds) {
            System.out.println(id);
        }
    }

    // UC5
    static void preserveInsertionOrder() {

        System.out.println("\n===== INSERTION ORDER BOGIES =====");

        for (String id : insertionOrderBogies) {
            System.out.println(id);
        }
    }

    // CORE METHOD
    static void addCoach(Coach coach) {

        if (uniqueCoachIds.contains(coach.coachId)) {
            System.out.println("Duplicate Bogie ID Detected: " + coach.coachId);
            return;
        }

        trainConsist.add(coach);
        uniqueCoachIds.add(coach.coachId);
        orderedCoachIds.add(coach.coachId);
        insertionOrderBogies.add(coach.coachId);
    }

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