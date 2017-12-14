# Merge Sort in Java

Recursively sort two halves, then merge them into a shared buffer. Taking from the left on ties preserves the order of equal elements.

## Big O complexity

For n elements, the implementation uses O(n log n) time and O(n) auxiliary space.

## Run

```sh
javac MergeSort.java
java MergeSort
```

Expected output

```text
[-2, 0, 4, 4, 5]
```
