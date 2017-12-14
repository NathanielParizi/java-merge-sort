import java.util.Arrays;

public final class MergeSort {
    public static void sort(int[] a) {
        sort(a, new int[a.length], 0, a.length);
    }

    private static void sort(int[] a, int[] buffer, int from, int to) {
        if (to - from < 2) return;
        int mid = from + (to - from) / 2;
        sort(a, buffer, from, mid);
        sort(a, buffer, mid, to);
        int left = from;
        int right = mid;
        for (int i = from; i < to; i++) {
            if (right == to || (left < mid && a[left] <= a[right])) buffer[i] = a[left++];
            else buffer[i] = a[right++];
        }
        System.arraycopy(buffer, from, a, from, to - from);
    }

    public static void main(String[] args) {
        int[] values = {5, -2, 4, 4, 0};
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}
