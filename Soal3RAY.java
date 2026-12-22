public class Soal3RAY {

    // Tarif jam pertama dijadikan konstanta karena berlaku untuk semua motor
    static final int TARIF_JAM_PERTAMA = 3000;
    // Tarif jam berikutnya dipisah karena lebih murah daripada jam pertama
    static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Batas biaya harian disimpan agar tagihan tidak melebihi ketentuan
    static final int BIAYA_MAKSIMAL = 15000;

    // Method ini memusatkan aturan tarif agar bisa dipakai berulang untuk motor mana pun
    static int hitungBiaya(int jam) {
        // Durasi nol atau negatif tidak dianggap parkir sehingga tidak boleh ditagih
        if (jam <= 0) {
            // Biaya nol dikembalikan untuk durasi yang tidak valid
            return 0;
        // Akhir pengecekan durasi
        }
        // Jam pertama dihitung sendiri, lalu sisa jamnya dikali tarif lanjutan
        int biaya = TARIF_JAM_PERTAMA + (jam - 1) * TARIF_JAM_BERIKUTNYA;
        // Parkir lama bisa menghasilkan biaya di atas batas harian
        if (biaya > BIAYA_MAKSIMAL) {
            // Biaya dipangkas ke batas maksimal sesuai aturan kampus
            biaya = BIAYA_MAKSIMAL;
        // Akhir pengecekan batas biaya
        }
        // Hasil dikembalikan agar bisa ditampilkan dan dijumlahkan di main
        return biaya;
    // Akhir method hitungBiaya
    }

    // Method ini menyeragamkan tampilan uang dengan titik sebagai pemisah ribuan
    static String rupiah(int angka) {
        // Koma diganti titik agar sesuai penulisan Rupiah di pengaturan bahasa apa pun
        return "Rp" + String.format("%,d", angka).replace(',', '.');
    // Akhir method rupiah
    }

    // Method main menjadi titik awal rekap parkir Pak Joko
    public static void main(String[] args) {
        // Lama parkir disimpan dalam array agar method cukup dipanggil lewat perulangan
        int[] lamaParkir = {1, 4, 10};
        // Total dimulai dari nol sebelum pendapatan tiap motor ditambahkan
        int totalPendapatan = 0;

        // Garis atas dicetak agar judul terlihat terpisah
        System.out.println("==============================");
        // Judul ditampilkan agar pengguna tahu program apa yang berjalan
        System.out.println("     PARKIR KAMPUS");
        // Garis bawah judul memisahkan judul dari isi
        System.out.println("==============================");
        // Setiap motor diproses bergantian dengan cara hitung yang sama
        for (int i = 0; i < lamaParkir.length; i++) {
            // Method dipanggil dengan durasi motor yang sedang diproses
            int biaya = hitungBiaya(lamaParkir[i]);
            // Nomor motor ditambah satu karena indeks array dimulai dari nol
            System.out.printf("Motor %d (%2d jam) : %s%n", i + 1, lamaParkir[i], rupiah(biaya));
            // Biaya motor ini dimasukkan ke pendapatan keseluruhan
            totalPendapatan += biaya;
        // Akhir perulangan semua motor
        }

        // Garis pemisah memisahkan rincian motor dengan total
        System.out.println("------------------------------");
        // Total ditampilkan agar Pak Joko tahu uang yang terkumpul
        System.out.println("Total pendapatan : " + rupiah(totalPendapatan));
        // Garis penutup menandai akhir laporan
        System.out.println("==============================");
    // Akhir method main
    }
// Akhir class Soal3
}
