public class Searching {
    public static long perbandingan;

    public static int linearSearch(int[] a, int target) {
        perbandingan = 0;
        for (int i = 0; i < a.length; i++) {
            perbandingan++;
            if (a[i] == target) return i;
        }
        return -1;
    }

    public static int interpolationSearch(int[] a, int target) {
        perbandingan = 0;
        int low = 0, high = a.length - 1;
        while (low <= high) {
            perbandingan++;
            if (target < a[low]) return -1;
            perbandingan++;
            if (target > a[high]) return -1;

            if (a[low] == a[high]) return low;

            int pos = low + (int) ((long) (target - a[low]) * (high - low) / (a[high] - a[low]));
            perbandingan++;
            if (a[pos] == target) return pos;
            if (a[pos] < target) low = pos + 1;
            else high = pos - 1;
        }
        return -1;
    }
}
