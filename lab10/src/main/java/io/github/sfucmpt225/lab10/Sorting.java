/*
 * Insertion sort and merge sort for arrays of ints. Complete the five methods
 * below. README.md explains each method and how your work is marked.
 *
 * - Replace each "throw new UnsupportedOperationException(...)" line with
 *   your code.
 * - You may add private helper methods.
 * - Do not use Arrays.sort, Collections.sort or any other sorting method or
 *   sorted collection from the Java library: you are writing the sorting
 *   yourself. You may use Arrays.copyOf, Arrays.copyOfRange, Arrays.toString,
 *   Arrays.equals and System.arraycopy.
 * - No array given to these methods is ever null (but it may be empty).
 */
import java.util.Arrays;

public class Sorting {

    /**
     * Returns true if a is sorted in ascending order, that is, if
     * a[0] <= a[1] <= ... <= a[a.length - 1], and false otherwise. Repeated
     * values are allowed: {1, 2, 2, 5} is sorted. An array with 0 or 1
     * elements is sorted. Must not change a.
     */
    public static boolean isSorted(int[] a) {
        // TODO
        throw new UnsupportedOperationException("isSorted() is not implemented yet");
    }

    /**
     * Does pass i of insertion sort (README.md, method 2).
     *
     * Before the pass, a[0..i-1] is sorted. The pass saves key = a[i],
     * shifts each element of a[0..i-1] that is GREATER than key one place to
     * the right, and puts key into the gap. Afterwards a[0..i] is sorted. The
     * elements after index i do not move.
     *
     * Returns the number of shifts: how many elements moved one place to the
     * right (0 if key was already in its place).
     *
     * @throws IllegalArgumentException if i < 1 or i >= a.length
     */
    public static int insertionPass(int[] a, int i) {
        // TODO
        throw new UnsupportedOperationException("insertionPass() is not implemented yet");
    }

    /**
     * Sorts a in ascending order with insertion sort: passes 1, 2, ...,
     * a.length - 1, one after another (README.md, method 3). Returns the
     * total number of shifts in all the passes.
     */
    public static int insertionSort(int[] a) {
        // TODO
        throw new UnsupportedOperationException("insertionSort() is not implemented yet");
    }

    /**
     * Merges two sorted arrays (README.md, method 4): returns a new array,
     * sorted in ascending order, that holds every element of left and every
     * element of right. Must not change left or right. You may assume that
     * left and right are both sorted.
     */
    public static int[] merge(int[] left, int[] right) {
        // TODO
        throw new UnsupportedOperationException("merge() is not implemented yet");
    }

    /**
     * Sorts with merge sort (README.md, method 5): returns a new array that
     * holds the elements of a in ascending order. Must not change a.
     */
    public static int[] mergeSort(int[] a) {
        // TODO
        throw new UnsupportedOperationException("mergeSort() is not implemented yet");
    }
}
