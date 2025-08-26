package tambola;

import java.util.*;

public class Tambola {

    public enum ClaimType {
        TOP_ROW, MIDDLE_ROW, BOTTOM_ROW, FULL_HOUSE, EARLY_FIVE
    }

    public static String validateClaim(int[][] ticket, List<Integer> announced, ClaimType claim) {
        Set<Integer> announcedSet = new HashSet<>(announced);
        int lastAnnounced = announced.get(announced.size() - 1);

        List<Integer> requiredNumbers = new ArrayList<>();
        switch (claim) {
            case TOP_ROW:
                requiredNumbers = extractRow(ticket, 0);
                break;
            case MIDDLE_ROW:
                requiredNumbers = extractRow(ticket, 1);
                break;
            case BOTTOM_ROW:
                requiredNumbers = extractRow(ticket, 2);
                break;
            case FULL_HOUSE:
                requiredNumbers = extractAll(ticket);
                break;
            case EARLY_FIVE:
                requiredNumbers = extractEarlyFive(ticket, announcedSet);
                break;
        }
        if (!announcedSet.containsAll(requiredNumbers)) return "Rejected";

        // Ensure the last number announced completes the pattern
        if (!requiredNumbers.contains(lastAnnounced)) return "Rejected";

        return "Accepted";
    }

    private static List<Integer> extractRow(int[][] ticket, int row) {
        List<Integer> rowNumbers = new ArrayList<>();
        for (int num : ticket[row]) {
            if (num != 0) rowNumbers.add(num);
        }
        return rowNumbers;
    }

    private static List<Integer> extractAll(int[][] ticket) {
        List<Integer> all = new ArrayList<>();
        for (int[] row : ticket) {
            for (int num : row) {
                if (num != 0) all.add(num);
            }
        }
        return all;
    }

    private static List<Integer> extractEarlyFive(int[][] ticket, Set<Integer> announcedSet) {
        List<Integer> matched = new ArrayList<>();
        for (int[] row : ticket) {
            for (int num : row) {
                if (num != 0 && announcedSet.contains(num)) {
                    matched.add(num);
                    if (matched.size() == 5) return matched;
                }
            }
        }
        return matched.size() == 5 ? matched : Collections.emptyList();
    }

    // Sample usage
    public static void main(String[] args) {
        int[][] ticket = {
                {4, 16, 0, 0, 48, 0, 63, 76, 0},
                {7, 0, 23, 38, 0, 52, 0, 0, 80},
                {9, 0, 25, 0, 0, 56, 64, 0, 83}
        };

        List<Integer> announced = Arrays.asList(90, 4, 46, 63, 89, 16, 76, 48);
        System.out.println(validateClaim(ticket, announced, ClaimType.TOP_ROW)); // Accepted

        announced = Arrays.asList(90, 4, 46, 63, 89, 16, 76, 48, 12);
        System.out.println(validateClaim(ticket, announced, ClaimType.TOP_ROW)); // Rejected
    }
}