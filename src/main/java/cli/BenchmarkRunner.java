package cli;

import algorithms.SelectionSort;
import metrics.PerformanceTracker;

import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int n = 1000;
        int runs = 5;
        Random random = new Random();

        for (int run = 1; run <= runs; run++) {
            int[] arr = random.ints(n, 0, 10000).toArray();
            PerformanceTracker tracker = new PerformanceTracker();
            SelectionSort sorter = new SelectionSort(tracker);

            long start = System.nanoTime();
            sorter.sort(arr);
            long end = System.nanoTime();

            System.out.println("Run " + run + " Time(ms): " + (end - start) / 1_000_000);
            System.out.println(tracker);
            System.out.println("Sorted? " + isSorted(arr));
            System.out.println("-----");
        }
    }

    private static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) return false;
        }
        return true;
    }
}
