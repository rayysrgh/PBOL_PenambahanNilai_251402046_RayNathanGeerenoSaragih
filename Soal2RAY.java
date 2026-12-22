public class Soal2RAY {

    // Method main menjadi titik awal perhitungan nilai Andi
    public static void main(String[] args) {
        // Kelima nilai disimpan dalam array agar bisa diproses dengan satu perulangan
        int[] nilaiKuis = {70, 85, 90, 60, 75};
        // Batas lulus dijadikan konstanta agar maksud angka 70 jelas
        final int BATAS_LULUS = 70;

        // Jumlah dimulai dari nol sebelum nilai ditambahkan satu per satu
        int jumlah = 0;
        // Nilai pertama dipakai sebagai pembanding awal untuk mencari yang tertinggi
        int tertinggi = nilaiKuis[0];
        // Nilai pertama juga dipakai sebagai pembanding awal untuk mencari yang terendah
        int terendah = nilaiKuis[0];

        // Perulangan mengunjungi setiap elemen array dari indeks pertama sampai terakhir
        for (int i = 0; i < nilaiKuis.length; i++) {
            // Setiap nilai diakumulasikan untuk keperluan rata-rata
            jumlah += nilaiKuis[i];
            // Nilai yang lebih besar harus menggantikan catatan tertinggi
            if (nilaiKuis[i] > tertinggi) {
                // Catatan tertinggi diperbarui dengan nilai yang baru ditemukan
                tertinggi = nilaiKuis[i];
            // Akhir pengecekan nilai tertinggi
            }
            // Nilai yang lebih kecil harus menggantikan catatan terendah
            if (nilaiKuis[i] < terendah) {
                // Catatan terendah diperbarui dengan nilai yang baru ditemukan
                terendah = nilaiKuis[i];
            // Akhir pengecekan nilai terendah
            }
        // Akhir perulangan seluruh nilai
        }

        // Jumlah diubah ke double agar angka desimal rata-rata tidak terbuang
        double rataRata = (double) jumlah / nilaiKuis.length;
        // Status disiapkan untuk diisi sesuai hasil perbandingan
        String status;
        // Rata-rata yang mencapai batas berarti Andi lulus
        if (rataRata >= BATAS_LULUS) {
            // Status lulus diberikan karena syarat terpenuhi
            status = "Lulus";
        // Kondisi lainnya berarti rata-rata masih di bawah batas
        } else {
            // Status remedial diberikan agar Andi memperbaiki nilainya
            status = "Remedial";
        // Akhir penentuan status
        }

        // Garis atas dicetak agar judul terlihat terpisah
        System.out.println("==============================");
        // Judul ditampilkan agar pengguna tahu program apa yang berjalan
        System.out.println("      HASIL KUIS ANDI");
        // Garis bawah judul memisahkan judul dari isi
        System.out.println("==============================");
        // Rata-rata ditampilkan sebagai gambaran kemampuan Andi secara keseluruhan
        System.out.println("Rata-rata       : " + rataRata);
        // Nilai tertinggi ditampilkan untuk menunjukkan capaian terbaik
        System.out.println("Nilai tertinggi : " + tertinggi);
        // Nilai terendah ditampilkan untuk menunjukkan yang perlu ditingkatkan
        System.out.println("Nilai terendah  : " + terendah);
        // Status ditampilkan untuk menjawab apakah Andi lulus
        System.out.println("Status          : " + status);
        // Garis penutup menandai akhir laporan
        System.out.println("==============================");
    // Akhir method main
    }
// Akhir class Soal2
}
