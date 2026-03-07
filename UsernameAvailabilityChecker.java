import java.util.*;

public class UsernameAvailabilityChecker {

    static HashMap<String,Integer> users = new HashMap<>();

    public static boolean checkAvailability(String username) {
        return !users.containsKey(username);
    }

    public static void register(String username) {
        users.put(username, users.getOrDefault(username,0)+1);
    }

    public static void main(String[] args) {

        register("john_doe");

        System.out.println("john_doe available? " + checkAvailability("john_doe"));
        System.out.println("jane_smith available? " + checkAvailability("jane_smith"));
    }
}