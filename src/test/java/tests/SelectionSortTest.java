package tests;

import algorithms.SelectionSort;
import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SelectionSortTest {

    @Test
    public void testEmptyArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);

        int[] arr = {};
        sorter.sort(arr);

        assertArrayEquals(new int[]{}, arr);
    }

    @Test
    public void testSingleElement() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);

        int[] arr = {42};
        sorter.sort(arr);

        assertArrayEquals(new int[]{42}, arr);
    }

    @Test
    public void testSortedArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);

        int[] arr = {1, 2, 3, 4, 5};
        sorter.sort(arr);

        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    public void testReverseArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);

        int[] arr = {5, 4, 3, 2, 1};
        sorter.sort(arr);

        assertArrayEquals(new int[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    public void testRandomArray() {
        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort sorter = new SelectionSort(tracker);

        int[] arr = {3, 8, 2, 1, 5};
        sorter.sort(arr);

        assertArrayEquals(new int[]{1, 2, 3, 5, 8}, arr);
    }
}
