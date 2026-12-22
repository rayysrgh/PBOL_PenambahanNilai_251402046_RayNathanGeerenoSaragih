import java.util.Scanner;

public class Soal1RAY {

    // Method pembantu dibuat agar validasi tidak ditulis dua kali untuk kopi dan teh
    static int bacaJumlah(Scanner input, String label) {
        // Perulangan tanpa batas dipakai agar kasir bisa mengulang sampai isiannya benar
        while (true) {
            // Label ditampilkan agar pengguna tahu data apa yang harus diisi
            System.out.print(label);
            // Seluruh baris dibaca agar sisa ketikan tidak mengganggu input berikutnya
            String teks = input.nextLine().trim();
            // Hanya 1 sampai 4 digit yang diterima agar huruf, minus, dan angka tak wajar tertolak
            if (teks.matches("\\d{1,4}")) {
                // Teks yang sudah valid diubah menjadi angka agar bisa dihitung
                return Integer.parseInt(teks);
            // Akhir pengecekan input valid
            }
            // Pesan kesalahan diberikan agar pengguna tahu cara memperbaiki isiannya
            System.out.println("Input tidak valid, masukkan angka 0 sampai 9999.");
        // Akhir perulangan validasi
        }
    // Akhir method bacaJumlah
    }

    // Method ini menyeragamkan tampilan uang dengan titik sebagai pemisah ribuan
    static String rupiah(int angka) {
        // Koma diganti titik agar sesuai penulisan Rupiah di pengaturan bahasa apa pun
        return "Rp" + String.format("%,d", angka).replace(',', '.');
    // Akhir method rupiah
    }

    // Method main menjadi titik awal jalannya program kasir
    public static void main(String[] args) {
        // Harga kopi dijadikan konstanta karena nilainya tetap selama program berjalan
        final int HARGA_KOPI = 5000;
        // Harga teh dijadikan konstanta agar mudah diubah di satu tempat
        final int HARGA_TEH = 3000;
        // Batas diskon diberi nama agar maksud angkanya jelas
        final int MINIMAL_DISKON = 50000;
        // Persentase diskon disimpan terpisah agar promo mudah diganti
        final int PERSEN_DISKON = 10;

        // Objek Scanner disiapkan untuk menerima input pengguna
        Scanner input = new Scanner(System.in);
        // Garis atas dicetak agar judul terlihat terpisah
        System.out.println("==============================");
        // Judul ditampilkan agar pengguna tahu program apa yang berjalan
        System.out.println("     WARUNG KOPI BU SARI");
        // Garis bawah judul memisahkan judul dari isi
        System.out.println("==============================");
        // Jumlah kopi diminta karena menentukan besar belanja
        int jumlahKopi = bacaJumlah(input, "Jumlah kopi    : ");
        // Jumlah teh diminta karena harganya berbeda dengan kopi
        int jumlahTeh = bacaJumlah(input, "Jumlah teh     : ");

        // Total harga adalah gabungan harga satuan dikali jumlah gelas tiap minuman
        int totalHarga = (jumlahKopi * HARGA_KOPI) + (jumlahTeh * HARGA_TEH);
        // Diskon dimulai dari nol karena tidak semua pembeli berhak mendapatkannya
        int diskon = 0;
        // Belanja yang mencapai batas minimal berhak atas potongan harga
        if (totalHarga >= MINIMAL_DISKON) {
            // Potongan dihitung dari persentase diskon terhadap total harga
            diskon = totalHarga * PERSEN_DISKON / 100;
        // Akhir pengecekan syarat diskon
        }
        // Total bayar adalah harga awal setelah dikurangi potongan
        int totalBayar = totalHarga - diskon;

        // Garis pemisah membedakan data masukan dengan hasil hitungan
        System.out.println("------------------------------");
        // Total harga ditampilkan agar pembeli tahu nilai belanja sebelum diskon
        System.out.println("Total harga    : " + rupiah(totalHarga));
        // Diskon ditampilkan agar pembeli tahu besar potongan yang didapat
        System.out.println("Diskon         : " + rupiah(diskon));
        // Total bayar ditampilkan sebagai jumlah uang yang harus diserahkan
        System.out.println("Total bayar    : " + rupiah(totalBayar));
        // Garis penutup menandai akhir laporan
        System.out.println("==============================");
        // Scanner ditutup karena input sudah tidak diperlukan
        input.close();
    // Akhir method main
    }
// Akhir class Soal1
}
