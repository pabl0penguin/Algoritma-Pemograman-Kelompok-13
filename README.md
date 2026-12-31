# Perbandingan Algoritma Sorting dan Searching

Tugas besar mata kuliah Algoritma dan Pemrograman, Teknik Informatika, Universitas Muhammadiyah Malang.

## Deskripsi Project

Project ini adalah program Java berbasis console untuk mengurutkan dan mencari data IPK mahasiswa. IPK disimpan dalam array satu dimensi sebagai IPK × 100, misalnya 3,75 menjadi 375. Kinerja setiap algoritma kemudian dibandingkan dari waktu eksekusi dan jumlah perbandingannya.

## Tujuan

- Menerapkan algoritma sorting dan searching menggunakan array.
- Mengukur waktu eksekusi dan jumlah perbandingan.
- Menganalisis kompleksitas waktu dan ruang (Big-O).
- Membandingkan kinerja dan karakteristik setiap algoritma.

## Algoritma

- **Sorting:** Insertion Sort, Selection Sort
- **Searching:** Linear Search, Interpolation Search

## Fitur

- Membangkitkan 10.000 data acak rentang 0–400 (seed 42)
- Menguji ukuran data 100, 1.000, 5.000, dan 10.000
- Menguji sorting pada data acak, ascending, dan descending
- Menguji searching pada target awal, tengah, akhir, dan tidak ditemukan
- Mengukur waktu eksekusi (rata-rata 5 kali) dan jumlah perbandingan
- Menyimpan hasil ke file CSV
- Mencari nilai berdasarkan masukan pengguna

## Struktur File

| File | Fungsi |
|---|---|
| `DataGenerator.java` | Membangkitkan data IPK |
| `Sorting.java` | Insertion Sort dan Selection Sort |
| `Searching.java` | Linear Search dan Interpolation Search |
| `Main.java` | Menjalankan pengujian dan pencarian |

## Cara Menjalankan Project

Pastikan **Git**, **JDK 8 atau lebih baru**, dan **IntelliJ IDEA** sudah terpasang.

### A. Clone Project dari GitHub

1. **Buat folder kosong** di komputer, misalnya `D:\Tugas-Alpro`.
2. **Buka terminal di dalam folder tersebut.**
   - Windows: klik kanan di folder → `Open in Terminal` atau `Git Bash Here`.
   - Linux/macOS: buka terminal, lalu pindah ke folder itu dengan `cd`.
3. **Clone repository.**

   ```bash
   git clone https://github.com/<username>/<nama-repository>.git
   ```

   - Ganti `<username>` dan `<nama-repository>` sesuai alamat repository.
   - Alamat lengkap bisa disalin dari tombol hijau **Code** di GitHub.

### B. Buka Project di IntelliJ IDEA

4. **Buka folder project.** Pilih `File` → `Open`, lalu pilih folder hasil clone.
   - Pilih folder yang berisi `Main.java`, bukan folder induknya.
   - Jika muncul **Trust Project**, pilih `Trust Project`.
5. **Atur JDK.** Buka `File` → `Project Structure` → `Project`, lalu pilih `SDK`.
6. **Tandai folder sumber.** Jika ikon tombol Run tidak muncul, klik kanan folder project → `Mark Directory as` → `Sources Root`.
7. **Jalankan program.** Buka `Main.java`, lalu klik tombol **Run**.
8. **Masukkan nilai yang dicari** di panel Run, misalnya `375`.

Hasil pengujian tersimpan di `hasil_sorting.csv` dan `hasil_searching.csv`.

## Anggota

- Devis Suherma - 202510370110056
- Muhammad Rizqi Erlangga Putra - 202510370110081

**Dosen Pengampu:** Nur Hayatin, S.ST., M.Kom., Ph.D.
