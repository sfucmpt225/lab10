# Lab10

Sorting puts data in order so that it can be searched, compared and shown quickly. In this assignment you write two classic sorting algorithms for arrays of `int`s. Insertion sort is simple and very fast on arrays that are almost sorted, but slow on large random ones. Merge sort splits the array in half, sorts each half and merges the two sorted halves, and is fast on any array. 

## Objectives

- Checking whether an array is sorted by comparing neighbouring elements.
- Doing one pass of insertion sort: shifting the larger elements of the sorted part to the right, and dropping the next element into the gap.
- Building insertion sort out of its passes, and counting its shifts: 0 for a sorted array, n(n − 1) / 2 for an array in reverse order.
- Merging two sorted arrays in a single pass, with one index into each.
- Writing merge sort with recursion: splitting the array, sorting each half, merging the halves.
- Noticing the difference between O(n²) and O(n log n) time on large arrays.

## Insertion sort

Insertion sort sorts an array the way many people sort a hand of cards: it keeps the front of the array sorted, and inserts the other elements into it, one at a time.

It works in **passes**. Before pass `i`, the first `i` elements, `a[0..i-1]`, are sorted: call them the **sorted part**. (Before pass 1, the sorted part is only `a[0]`, and one element is always sorted.) Pass `i`:

1. saves `key = a[i]`, the element to insert;
2. walks left through the sorted part, starting at `a[i - 1]`, and **shifts** each element that is greater than `key` one place to the right;
3. stops at the first element that is not greater than `key`, or at the front of the array, and puts `key` into the gap.

Now `a[0..i]` is sorted. Passes 1, 2, ..., `a.length - 1`, one after another, sort the whole array.

Here is pass 4 on `[2, 4, 5, 6, 1, 3]`, whose sorted part is `[2, 4, 5, 6]`. The `_` marks the gap:

```text
key = a[4] = 1                 [2, 4, 5, 6, _, 3]
6 > 1, so shift 6              [2, 4, 5, _, 6, 3]
5 > 1, so shift 5              [2, 4, _, 5, 6, 3]
4 > 1, so shift 4              [2, _, 4, 5, 6, 3]
2 > 1, so shift 2              [_, 2, 4, 5, 6, 3]
the front: put key in the gap  [1, 2, 4, 5, 6, 3]     4 shifts, and a[0..4] is sorted
```

The 3 at the end does not move: it is the key of pass 5. Here is the whole sort of `[5, 2, 4, 6, 1, 3]`, **the README's example**:

| Pass | `key` | Before the pass | Shifted | After the pass | Shifts |
|:--|:--|:--|:--|:--|:--|
| 1 | 2 | `[5, 2, 4, 6, 1, 3]` | 5 | `[2, 5, 4, 6, 1, 3]` | 1 |
| 2 | 4 | `[2, 5, 4, 6, 1, 3]` | 5 | `[2, 4, 5, 6, 1, 3]` | 1 |
| 3 | 6 | `[2, 4, 5, 6, 1, 3]` | nothing: 5 is not greater than 6 | `[2, 4, 5, 6, 1, 3]` | 0 |
| 4 | 1 | `[2, 4, 5, 6, 1, 3]` | 6, 5, 4, 2 | `[1, 2, 4, 5, 6, 3]` | 4 |
| 5 | 3 | `[1, 2, 4, 5, 6, 3]` | 6, 5, 4 | `[1, 2, 3, 4, 5, 6]` | 3 |

That is 1 + 1 + 0 + 4 + 3 = **9 shifts** in all.

**Shifts measure the work.** Each shift fixes one pair of elements that were out of order, so the total number of shifts is the number of such pairs: 9 for this array. An array that is already sorted needs no shifts: every pass stops at once, so insertion sort takes only O(n) time. An array in reverse order needs the most: every pass shifts its whole sorted part, 1 + 2 + ... + (n − 1) = n(n − 1) / 2 shifts, which is O(n²) time.

**Equal values.** Shift only the elements that are **greater** than the key, not the ones equal to it. An element equal to the key stays in front of it, so equal values keep their order (this makes insertion sort **stable**). For example, pass 4 on `[1, 3, 3, 5, 3, 0]` (key 3) shifts only the 5, and gives `[1, 3, 3, 3, 5, 0]`: 1 shift.

## Merge sort

Merge sort is a **divide and conquer** algorithm:

1. **Split** the array into two halves. With `mid = a.length / 2`, the left half is `a[0..mid-1]` and the right half is `a[mid..a.length-1]`. If the length is odd, the right half is one element longer.
2. **Sort** each half with merge sort itself: this is recursion. An array of 0 or 1 elements is already sorted, and that is where the recursion stops.
3. **Merge** the two sorted halves into one sorted array.

Here is merge sort on `[38, 27, 43, 3, 9, 82, 10]`. The top half of the picture splits the arrays, and the bottom half merges them back together:

```text
                 [38, 27, 43, 3, 9, 82, 10]
                  /                      \
          [38, 27, 43]              [3, 9, 82, 10]
            /      \                  /         \
         [38]   [27, 43]          [3, 9]      [82, 10]
                 /    \           /    \       /    \
               [27]  [43]       [3]   [9]   [82]   [10]
                 \    /           \    /       \    /
         [38]   [27, 43]          [3, 9]      [10, 82]
            \      /                  \         /
          [27, 38, 43]              [3, 9, 10, 82]
                  \                      /
                 [3, 9, 10, 27, 38, 43, 82]
```

**Merging** is where the work is done. Both halves are sorted, so the smallest element that is left in either one is at its front. Again and again, compare the front elements of the two halves, and move the smaller one to the end of the result. When one half runs out, copy the rest of the other. Here is the last merge in the picture (the columns `left` and `right` show the elements not yet taken):

```text
left           right            compare     take    result so far
[27, 38, 43]   [3, 9, 10, 82]   27 and 3    3       [3]
[27, 38, 43]   [9, 10, 82]      27 and 9    9       [3, 9]
[27, 38, 43]   [10, 82]         27 and 10   10      [3, 9, 10]
[27, 38, 43]   [82]             27 and 82   27      [3, 9, 10, 27]
[38, 43]       [82]             38 and 82   38      [3, 9, 10, 27, 38]
[43]           [82]             43 and 82   43      [3, 9, 10, 27, 38, 43]
[]             [82]             left has run out: copy the rest of right
                                                    [3, 9, 10, 27, 38, 43, 82]
```

A merge looks at each element once, so it takes O(n) time for n elements. Each level of the picture merges all n elements, and there are about log₂ n levels (halving 500,000 again and again reaches 1 after about 19 halvings). So merge sort takes O(n log n) time on any array: about 10 million steps for 500,000 random values, against about 60 billion shifts for insertion sort. That is a fraction of a second, against several minutes.

## Files

| File | What to do |
|:--|:--|
| `README.md` | These instructions. |
| `Sorting.java` | Complete the five methods marked `TODO`. |
| `Main.java` | Example tests. Run it to check your work. |

Each of the five methods currently throws an `UnsupportedOperationException`. Replace that line with your code. The files compile as they are, so you can work on one method at a time.

In this README, arrays are written the way `Arrays.toString` prints them: `[5, 2, 4]` is the array `new int[]{5, 2, 4}`. `a[p..q]` means the elements `a[p]`, `a[p + 1]`, ..., `a[q]`.

## Rules

1. **Keep the method headers.** Do not rename the class or the five methods, change their parameters or return types, make them non-static, or replace the `package` line. I will call your methods exactly as `Main.java` does.
2. **One file.** All of your code goes in `Sorting.java`. It must compile on its own, using only the standard Java library. You may add private helper methods.
3. **Write the sorting yourself.** Do not use `Arrays.sort`, `Arrays.parallelSort`, `Collections.sort`, `List.sort` or a stream's `sorted()`, and do not use a collection that keeps its elements in order (`TreeSet`, `TreeMap`, `PriorityQueue`, ...). I will flag any use of them. You may use `Arrays.copyOf`, `Arrays.copyOfRange`, `Arrays.toString`, `Arrays.equals` and `System.arraycopy`.
4. **Exceptions.** The only exception your code may throw is an `IllegalArgumentException` from `insertionPass()` when `i` is not from 1 to `a.length - 1`. Do not call `System.exit`.

## Testing

Run `Main` from your IDE. `Main` runs the examples above and prints `PASS`, `FAIL`, `ERROR` (an exception was thrown), `TOO SLOW` or `NOT DONE` for each one:

```text
isSorted(int[])
  PASS      isSorted([1, 2, 2, 5]): true
  PASS      isSorted([1, 3, 2]): false
  ...
insertionPass(int[], int)
  PASS      insertionPass([5, 2, 4, 6, 1, 3], 1): the array afterwards: [2, 5, 4, 6, 1, 3]
  PASS      insertionPass([5, 2, 4, 6, 1, 3], 1) returns: 1
  ...
  FAIL      insertionPass([1, 3, 3, 5, 3, 0], 4) returns (only the 5 is greater than the key 3): expected 1, got 3
  ...
merge(int[], int[])
  FAIL      merge([1, 4, 7, 9], [2, 3, 8, 10]): expected [1, 2, 3, 4, 7, 8, 9, 10], got [1, 2, 3, 4, 7, 8, 9, 0]
  ...
mergeSort(int[])
  NOT DONE  mergeSort([38, 27, 43, 3, 9, 82, 10]): mergeSort() is not implemented yet
  ...

Passed 24 of 39 checks.
```

`Main` is not marked. I will use my own arrays (empty arrays, repeated values, `Integer.MIN_VALUE` and `Integer.MAX_VALUE`, hundreds of random arrays, and arrays of up to 1,000,000 elements), so passing every check in `Main` does not guarantee full marks. Add your own checks: copy a `check(...)` line in `main` and change the call and the expected answer.

## Rubric

**40 test cases × 1 mark = 40 marks**. 

| Method | Marks | What its test cases check |
|:--|:--|:--|
| `isSorted(int[])` | 5 | 1. arrays of 0, 1 and 2 elements · 2. longer arrays: sorted ones (some with repeated values) and ones in reverse order · 3. one pair of neighbours out of order: at the start, in the middle or at the end · 4. negative numbers, Integer.MIN_VALUE and Integer.MAX_VALUE · 5. 100 random arrays, half of them sorted |
| `insertionPass(int[], int)` | 8 | 1. the README's example: the array after each of passes 1 to 5 · 2. a key that moves to the front of the array · 3. a key that moves part of the way, or stays where it is · 4. the elements after index i do not move · 5. the README's example: the number of shifts in each of passes 1 to 5 · 6. the number of shifts in other passes (from 0 to 6 shifts) · 7. equal values: only the elements greater than the key are shifted · 8. an index i outside 1 to a.length - 1 throws an IllegalArgumentException and changes nothing |
| `insertionSort(int[])` | 9 | 1. the README's example and other small arrays: the array afterwards · 2. the empty array and arrays of 1 or 2 elements: the array afterwards and the number of shifts · 3. arrays that are already sorted, or in reverse order: the array afterwards · 4. repeated values, negative numbers, Integer.MIN_VALUE and Integer.MAX_VALUE: the array afterwards · 5. the README's example and other small arrays: the number of shifts · 6. the number of shifts for sorted arrays (0) and for arrays in reverse order (n(n - 1) / 2) · 7. equal values are not shifted: the number of shifts for arrays with repeated values · 8. 200 random arrays: the array afterwards and the number of shifts · 9. arrays of 300,000 elements that are already (almost) sorted: insertion sort must take O(n) time on them |
| `merge(int[], int[])` | 9 | 1. the README's example and other arrays of the same length · 2. arrays of different lengths · 3. one or both arrays empty · 4. every element of one array is smaller than every element of the other · 5. repeated values, within and across the two arrays · 6. negative numbers, Integer.MIN_VALUE and Integer.MAX_VALUE · 7. returns the right array, and does not change left or right · 8. 200 random pairs of sorted arrays · 9. two arrays of 500,000 elements each: merge must take O(n + m) time |
| `mergeSort(int[])` | 9 | 1. the README's example and other small arrays · 2. the empty array and arrays of 1 or 2 elements · 3. arrays of every length from 3 to 16 · 4. arrays that are already sorted, or in reverse order · 5. repeated values, and arrays whose values are all equal · 6. negative numbers, Integer.MIN_VALUE and Integer.MAX_VALUE · 7. returns the right array, and does not change the array it is given · 8. 200 random arrays · 9. 500,000 random values: merge sort must take O(n log n) time |
| **Total** | **40** | | 

## Submission
Zip the project directory and submit the ZIP file to Canvas.
**Please do not remove any build artifacts or manifest files generated by NetBeans, and do not modify the directory structure. Zip the project directory exactly as it is.**

**Your program must compile and execute successfully. If the program fails to compile or crashes during execution, the submission will receive a grade of zero.**

## Deadline
Sunday, November 29, 2026, at 11:59 PM PDT

