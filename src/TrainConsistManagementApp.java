import java.util.*;
import java.util.stream.Collectors;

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
    static HashMap<String, Integer> bogieCapacityMap = new HashMap<>();

    public static void main(String[] args) {

        initializeTrain();
        addPassengerBogies();
        trackUniqueBogies();
        maintainOrderedBogies();
        preserveInsertionOrder();
        mapBogieCapacity();
        sortBogiesByCapacity();
        filterPassengerBogies();
        groupBogiesByType();
        countTotalSeats();   // UC10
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
        for (String id : orderedCoachIds)
            System.out.println(id);
    }

    // UC5
    static void preserveInsertionOrder() {

        System.out.println("\n===== INSERTION ORDER BOGIES =====");
        for (String id : insertionOrderBogies)
            System.out.println(id);
    }

    // UC6
    static void mapBogieCapacity() {

        System.out.println("\n===== BOGIE CAPACITY MAP =====");

        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    // UC7
    static void sortBogiesByCapacity() {

        System.out.println("\n===== BOGIES SORTED BY CAPACITY =====");

        ArrayList<Coach> sortedList = new ArrayList<>(trainConsist);

        Collections.sort(sortedList, new Comparator<Coach>() {
            @Override
            public int compare(Coach c1, Coach c2) {
                return Integer.compare(c1.capacity, c2.capacity);
            }
        });

        for (Coach c : sortedList) {
            System.out.println(
                    c.coachId + " | " + c.type + " | Capacity: " + c.capacity
            );
        }
    }

    // UC8
    static void filterPassengerBogies() {

        System.out.println("\n===== PASSENGER BOGIES (FILTERED) =====");

        List<Coach> passengerBogies = trainConsist.stream()
                .filter(c -> !c.type.equalsIgnoreCase("Engine"))
                .collect(Collectors.toList());

        for (Coach c : passengerBogies) {
            System.out.println(
                    c.coachId + " | " + c.type + " | Capacity: " + c.capacity
            );
        }
    }

    // UC9
    static void groupBogiesByType() {

        System.out.println("\n===== BOGIES GROUPED BY TYPE =====");

        Map<String, List<Coach>> grouped =
                trainConsist.stream()
                        .collect(Collectors.groupingBy(c -> c.type));

        for (String type : grouped.keySet()) {

            System.out.println("\nType: " + type);

            for (Coach c : grouped.get(type)) {
                System.out.println(
                        c.coachId + " | Capacity: " + c.capacity
                );
            }
        }
    }

    // UC10
    static void countTotalSeats() {

        System.out.println("\n===== TOTAL TRAIN CAPACITY =====");

        int totalSeats = trainConsist.stream()
                .map(c -> c.capacity)
                .reduce(0, Integer::sum);

        System.out.println("Total Seats Available: " + totalSeats);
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
        bogieCapacityMap.put(coach.coachId, coach.capacity);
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