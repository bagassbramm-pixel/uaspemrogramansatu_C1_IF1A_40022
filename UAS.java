import java.util.Scanner;

public class UAS {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] nama = new String[2];
        String[] judul = new String[2];
        int[] hari = new int[2];
        String[] jenis = new String[2];
        double[] totalBiaya = new double[2];
        String[] kategori = new String[2];

        int jumlahData = 0;
        int pilihan;

        do {
            System.out.println("\n Menu Utama ");
            System.out.println("1. Peminjaman Buku");
            System.out.println("2. Data Peminjaman");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    if (jumlahData >= 2) {
                        System.out.println("Data peminjaman sudah full");
                        break;
                    }

                    System.out.print("Nama Peminjam : ");
                    nama[jumlahData] = input.nextLine();

                    System.out.print("Judul Buku : ");
                    judul[jumlahData] = input.nextLine();

                    System.out.print("Lama Peminjaman (hari): ");
                    hari[jumlahData] = input.nextInt(); 
                    input.nextLine();

                    System.out.print("Jenis Anggota (Siswa/Mahasiswa/Umum): ");
                    jenis[jumlahData] = input.nextLine();

                    int biayaPerHari = 0;
                    if (jenis[jumlahData].equalsIgnoreCase("Siswa")) {
                        biayaPerHari = 1000;
                    } else if (jenis[jumlahData].equalsIgnoreCase("Mahasiswa")) {
                        biayaPerHari = 1500;
                    } else if (jenis[jumlahData].equalsIgnoreCase("Umum")) {
                        biayaPerHari = 2000;
                    } else {
                        System.out.println("Jenis anggota tidak benar");
                        break;
                    }


                    totalBiaya[jumlahData] = biayaPerHari * hari[jumlahData];

                    if (hari[jumlahData] > 7) {
                        totalBiaya[jumlahData] *= 0.9;
                    }

                    
                    if (totalBiaya[jumlahData] < 10000) {
                        kategori[jumlahData] = "Hemat";
                    } else if (totalBiaya[jumlahData] <= 10000) {
                        kategori[jumlahData] = "Standar";
                    } else {
                        kategori[jumlahData] = "Premium";
                    }

                    System.out.println("Data sudah disimpan");
                    jumlahData++;
                    break;

                case 2:
                     if (jumlahData == 0) {
                        System.out.println("Belum ada yg Meminjam buku");
                    } else {
                        System.out.println("\n Data Peminjaman Buku");
                        for (int i = 0; i < jumlahData; i++) {
                            System.out.println("Data ke-" + (i + 1));
                            System.out.println("Nama Peminjam : " + nama[i]);
                            System.out.println("Judul Buku    : " + judul[i]);
                            System.out.println("Lama Pinjam   : " + hari[i] + " hari");
                            System.out.println("Jenis Anggota : " + jenis[i]);
                            System.out.println("Total Biaya   : Rp" + totalBiaya[i]);
                            System.out.println("Kategori      : " + kategori[i]);
                        }

                    }
                    break;

                case 3:
                    System.out.println("Terima kasih sudah memakai websiteku :D -bram");
                    break;

                default:
                    System.out.println("Pilihan tidak benar");
            }

        } while (pilihan != 3);

        input.close();
    }
}