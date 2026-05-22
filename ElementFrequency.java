import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;

public class ElementFrequency {
    public static void main(String[] args) {
        ArrayList<String> votes = new ArrayList<>(Arrays.asList(
            "Alice", "Bob", "Alice", "Charlie", "Bob", "Alice"
        ));
        
        System.out.println("All votes: " + votes);
        
        // Use a HashSet to get unique names so we don't print the same person twice
        HashSet<String> uniqueCandidates = new HashSet<>(votes);
        
        for (String candidate : uniqueCandidates) {
            int count = Collections.frequency(votes, candidate);
            System.out.println(candidate + " received " + count + " votes.");
        }
    }
}