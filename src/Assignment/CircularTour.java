
package Assignment;

import java.util.*;
public class CircularTour {
    public static int findStartingPoint(int[] petrol, int[] distance) {
        int n = petrol.length;
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            q.add(i);
        }
        int balance = 0;
        int total = 0;
        int start = 0;
        for (int i = 0; i < n; i++) {
            balance += petrol[i] - distance[i];
            total += petrol[i] - distance[i];
            if (balance < 0) {
                start = i + 1;
                balance = 0;
            }
        }
        if (total < 0) {
            return -1;
        }
        return start;
    }
    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        int result = findStartingPoint(petrol, distance);
        System.out.println("Starting Pump: " + result);
    }
}
