public class Sorting {
    public static long perbandingan;

    public static void insertionSort(int[] a) {
        perbandingan = 0;
        for (int i = 1; i < a.length; i++) {
            int kunci = a[i];
            int j = i - 1;
            while (j >= 0) {
                perbandingan++;
                if (a[j] <= kunci) break;
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = kunci;
        }
    }

    public static void selectionSort(int[] a) {
        perbandingan = 0;
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) {
                perbandingan++;
                if (a[j] < a[min]) min = j;
            }
            int temp = a[i];
            a[i] = a[min];
            a[min] = temp;
        }
    }
}
