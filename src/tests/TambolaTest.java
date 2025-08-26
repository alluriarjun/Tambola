package tests;

import org.junit.Test;
import java.util.*;
import tambola.Tambola;

import static org.junit.Assert.assertEquals;

public class TambolaTest {

    @Test
    public void testTopRowAccepted() {
        int[][] ticket = {
                {4, 16, 0, 0, 48, 0, 63, 76, 0},
                {7, 0, 23, 38, 0, 52, 0, 0, 80},
                {9, 0, 25, 0, 0, 56, 64, 0, 83}
        };
        List<Integer> announced = Arrays.asList(90, 4, 46, 63, 89, 16, 76, 48);
        String result = Tambola.validateClaim(ticket, announced, Tambola.ClaimType.TOP_ROW);
        assertEquals("Accepted", result);
    }

    @Test
    public void testTopRowRejected() {
        int[][] ticket = {
                {4, 16, 0, 0, 48, 0, 63, 76, 0},
                {7, 0, 23, 38, 0, 52, 0, 0, 80},
                {9, 0, 25, 0, 0, 56, 64, 0, 83}
        };
        List<Integer> announced = Arrays.asList(90, 4, 46, 63, 89, 16, 76, 48, 12);
        String result = Tambola.validateClaim(ticket, announced, Tambola.ClaimType.TOP_ROW);
        assertEquals("Rejected", result);
    }

    @Test
    public void testFullHouseFailed() {
        int[][] ticket = {
                {1, 2, 3, 10, 0, 0, 0, 11, 0},
                {0, 0, 4, 5, 6, 0, 0, 12, 13},
                {14, 0, 0, 15, 0, 9, 0, 7, 8}
        };
        List<Integer> announced = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        String result = Tambola.validateClaim(ticket, announced, Tambola.ClaimType.FULL_HOUSE);
        assertEquals("Rejected", result);
    }

    @Test
    public void testFullHouseAccepted() {
        int[][] ticket = {
                {1, 42, 3, 10, 0, 0, 0, 11, 0},
                {0, 0, 4, 25, 6, 0, 0, 12, 13},
                {14, 0, 0, 15, 0, 9, 0, 7, 78}
        };
        List<Integer> announced = Arrays.asList(1, 42, 3, 4, 25, 6, 7, 78, 98, 99, 9, 10, 11, 12, 13, 14,15);
        String result = Tambola.validateClaim(ticket, announced, Tambola.ClaimType.FULL_HOUSE);
        assertEquals("Accepted", result);
    }

    @Test
    public void testFullHouseMissedCountRejected() {
        int[][] ticket = {
                {1, 42, 3, 10, 0, 0, 0, 11, 0},
                {0, 0, 4, 25, 6, 0, 0, 12, 13},
                {14, 0, 0, 15, 0, 9, 0, 7, 78}
        };
        List<Integer> announced = Arrays.asList(1, 42, 3, 4, 25, 6, 7, 78, 98, 99, 9, 10, 11, 12, 13, 14, 15, 16, 18);
        String result = Tambola.validateClaim(ticket, announced, Tambola.ClaimType.FULL_HOUSE);
        assertEquals("Rejected", result);
    }
}

