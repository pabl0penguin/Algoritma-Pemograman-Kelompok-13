import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static final int[] UKURAN = {100, 1000, 5000, 10000};
    static final int ULANG = 5;

    public static void main(String[] args) throws FileNotFoundException {
        int[] data = DataGenerator.buat(10000);

        tampilkanContoh(data);
        ujiCoba(data);
        ujiSorting(data);
        ujiSearching(data);
        cariManual(data);
    }

    static void tampilkanContoh(int[] data) {
        int[] contoh = Arrays.copyOf(data, 10);
        System.out.println("Sebelum sorting : " + Arrays.toString(contoh));
        int[] salinan = contoh.clone();
        Sorting.insertionSort(contoh);
        Sorting.selectionSort(salinan);
        System.out.println("Insertion Sort  : " + Arrays.toString(contoh));
        System.out.println("Selection Sort  : " + Arrays.toString(salinan));
    }

    static void ujiCoba(int[] data) {
        int[] kecil = Arrays.copyOf(data, 1000);
        for (int i = 0; i < 200; i++) {
            Sorting.insertionSort(kecil.clone());
            Sorting.selectionSort(kecil.clone());
        }
        Arrays.sort(kecil);
        for (int i = 0; i < 20000; i++) {
            Searching.linearSearch(kecil, i % 402);
            Searching.interpolationSearch(kecil, i % 402);
        }
    }

    static final String GARIS_SORT = "+-----------+--------+------------+--------------+--------------+";
    static final String GARIS_CARI = "+---------------+--------+-----------+--------+--------+------------+--------------+";
    static PrintWriter csv;

    static void ujiSorting(int[] data) throws FileNotFoundException {
        csv = new PrintWriter("hasil_sorting.csv");
        csv.println("Algoritma,Ukuran,Kondisi,Waktu(ns),Perbandingan");
        System.out.println("\nHASIL SORTING");
        System.out.println(GARIS_SORT);
        System.out.printf("| %-9s | %6s | %-10s | %12s | %12s |%n",
                "Algoritma", "Ukuran", "Kondisi", "Waktu (ns)", "Perbandingan");
        System.out.println(GARIS_SORT);
        for (int n : UKURAN) {
            int[] acak = Arrays.copyOf(data, n);
            int[] naik = acak.clone();
            Arrays.sort(naik);
            int[] turun = new int[n];
            for (int i = 0; i < n; i++) turun[i] = naik[n - 1 - i];

            int[][] kondisi = {acak, naik, turun};
            String[] nama = {"Random", "Ascending", "Descending"};
            for (int k = 0; k < 3; k++) {
                ukurSorting("Insertion", kondisi[k], nama[k], naik);
                ukurSorting("Selection", kondisi[k], nama[k], naik);
            }
            System.out.println(GARIS_SORT);
        }
        csv.close();
    }

    static void ukurSorting(String algoritma, int[] asal, String kondisi, int[] benar) {
        long total = 0;
        for (int r = 0; r < ULANG; r++) {
            int[] salinan = asal.clone();
            long mulai = System.nanoTime();
            if (algoritma.equals("Insertion")) Sorting.insertionSort(salinan);
            else Sorting.selectionSort(salinan);
            total += System.nanoTime() - mulai;
            if (!Arrays.equals(salinan, benar))
                throw new IllegalStateException(algoritma + " salah mengurutkan");
        }
        System.out.printf("| %-9s | %6d | %-10s | %12d | %12d |%n",
                algoritma, asal.length, kondisi, total / ULANG, Sorting.perbandingan);
        csv.println(algoritma + "," + asal.length + "," + kondisi + ","
                + total / ULANG + "," + Sorting.perbandingan);
    }

    static void ujiSearching(int[] data) throws FileNotFoundException {
        csv = new PrintWriter("hasil_searching.csv");
        csv.println("Algoritma,Ukuran,Posisi,Target,Indeks,Waktu(ns),Perbandingan");
        System.out.println("\nHASIL SEARCHING (data terurut)");
        System.out.println(GARIS_CARI);
        System.out.printf("| %-13s | %6s | %-9s | %6s | %6s | %10s | %12s |%n",
                "Algoritma", "Ukuran", "Posisi", "Target", "Indeks", "Waktu (ns)", "Perbandingan");
        System.out.println(GARIS_CARI);
        for (int n : UKURAN) {
            int[] a = Arrays.copyOf(data, n);
            Arrays.sort(a);
            int[] target = {a[0], a[n / 2], a[n - 1], 401};
            String[] posisi = {"Awal", "Tengah", "Akhir", "Tidak ada"};
            for (int t = 0; t < 4; t++) {
                ukurSearching("Linear", a, target[t], posisi[t]);
                ukurSearching("Interpolation", a, target[t], posisi[t]);
            }
            System.out.println(GARIS_CARI);
        }
        csv.close();
    }

    static void ukurSearching(String algoritma, int[] a, int target, String posisi) {
        long total = 0;
        int indeks = -1;
        for (int r = 0; r < ULANG; r++) {
            long mulai = System.nanoTime();
            if (algoritma.equals("Linear")) indeks = Searching.linearSearch(a, target);
            else indeks = Searching.interpolationSearch(a, target);
            total += System.nanoTime() - mulai;
        }
        System.out.printf("| %-13s | %6d | %-9s | %6d | %6d | %10d | %12d |%n",
                algoritma, a.length, posisi, target, indeks, total / ULANG, Searching.perbandingan);
        csv.println(algoritma + "," + a.length + "," + posisi + "," + target + ","
                + indeks + "," + total / ULANG + "," + Searching.perbandingan);
    }

    static void cariManual(int[] data) {
        int[] a = data.clone();
        Arrays.sort(a);
        Scanner input = new Scanner(System.in);
        System.out.print("\nMasukkan IPK x 100 yang dicari (contoh 375): ");
        if (!input.hasNextInt()) {
            System.out.println("Input harus bilangan bulat.");
            return;
        }
        int target = input.nextInt();
        tampil("Linear", a, target, true);
        tampil("Interpolation", a, target, false);
    }

    static void tampil(String algoritma, int[] a, int target, boolean linear) {
        long mulai = System.nanoTime();
        int indeks = linear ? Searching.linearSearch(a, target) : Searching.interpolationSearch(a, target);
        long waktu = System.nanoTime() - mulai;
        String hasil = indeks >= 0 ? "ditemukan di indeks " + indeks : "data tidak ditemukan";
        System.out.println(algoritma + ": " + hasil + " (" + Searching.perbandingan
                + " perbandingan, " + waktu + " ns)");
    }
}
