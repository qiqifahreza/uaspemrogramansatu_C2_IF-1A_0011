import java.util.Scanner;

public class uas2 {
    Scanner sc = new Scanner(System.in);
    String[] nama = new String[2];
    String[] judul = new String[2];
    String[] jenis = new String[2];
    int[] hari = new int[2];
    double[] totalBiaya = new double[2];
    String[] kategori = new String[2];



    int jumlahData = 0;
public void inputData() {
        if (jumlahData >= 2) {
            System.out.println("Data sudah penuh(maksimal 2).");
            return;
        }

        System.out.println("\n=== Input Peminjaman ===");
        System.out.print("Nama Peminjam: ");
        nama[jumlahData] = sc.nextLine();
        System.out.print("Judul Buku: ");
        judul[jumlahData] = sc.nextLine();
        System.out.print("Jumlah Hari: ");
	    hari[jumlahData] = sc.nextInt();
        System.out.println("Jenis Anggota:");
        System.out.println("1. Siswa");
        System.out.println("2. Mahasiswa");
        System.out.println("3. Umum");
        System.out.print("Pilih: ");
        int pilihJenis = sc.nextInt();
        sc.nextLine();

        switch (pilihJenis) {
            case 1:
                jenis[jumlahData] = "Siswa";
                break;
            case 2:
                jenis[jumlahData] = "Mahasiswa";
                break;
            case 3:
                jenis[jumlahData] = "Umum";
                break;
                default:
                    jenis[jumlahData] = "Tidak Diketahui";
        }
        totalBiaya[jumlahData] = hitungBiaya(hari[jumlahData], pilihJenis);
        kategori[jumlahData] = tentukanKategori(totalBiaya[jumlahData]);
        jumlahData++;
        System.out.println("Data berhasil disimpan.");
    }
    
    public int inputPilihan () {
    try {
        int pilih = sc.nextInt();
        sc.nextLine();
        return pilih;
    } catch (Exception e) {
        sc.nextLine();
        return -1;
    }
}
public void  tampilMenu() {
        System.out.println("Menu Perpustakaan");
        System.out.println("1. Peminjaman Buku");
        System.out.println("2. Tampilkan Semua data");
        System.out.println("3. Ringkasan Peminjaman");
        System.out.println("4. Keluar");
        System.out.println("Pilih menu");
    }

    public double hitungBiaya(int hari, int pilihanJenis) {
        double harga = 0;
        switch (pilihanJenis) {
            case 1:
                harga = 1000;
                break;
            case 2:
                harga = 1500;
                break;
            case 3:
                harga = 2000;
                break;
        }
        double total = hari * harga;
        if (hari > 7) {
            total = total * 0.9;
        }
        return total;
    }
    public String tentukanKategori(double biaya) {
        if (biaya < 10000) {
            return "Hemat";
        } else if (biaya <= 20000) {
            return "Standar";
        } else {
            return "Premium";
        }
    }
    
            public void tampilData() {
                if (jumlahData == 0) {
                    System.out.println("Belum ada data peminjaman");
                    return;
                }
                    System.out.println("\n==== DAFTAR PEMINJAMAN ====");
                    for (int i = 0; i < jumlahData; i++){
                        System.out.println((i + 1) + ". " +
                        nama[i] + "|" +
                        judul[i] + "|" +
                        jenis[i] + "|" +
                        hari[i] + "|" +
                        totalBiaya[i] + " | " +
                        kategori[i]);
                    }
                }
                public void ringkasan(){
                    if (jumlahData == 0) {
                        System.out.println("Belum ada data untuk di ringkas.");
                        return;
                    }
                    double totalPendapatan = 0;
                    int Siswa = 0, Mahasiswa = 0, Umum = 0;
                    for (int i = 0; i < jumlahData; i++) {
                        totalPendapatan += totalBiaya[i];
                        if (jenis[i].equals("Siswa")) Siswa++;
                        else if (jenis[i].equals("Mahasiswa")) Mahasiswa++;
                        else if (jenis[i].equals("Umum")) Umum++;
                }
                    System.out.println("\n=== RINGKASAN ===");
                    System.out.println("Total Pendapatan: Rp" + totalPendapatan);
                    System.out.println("Jumlah Siswa: " + Siswa);
                    System.out.println("Jumlah Mahasiswa: " + Mahasiswa);
                    System.out.println("Jumlah Umum: " + Umum);
            }
    public static void main(String[] args) {
        uas2 obj = new uas2();
        boolean jalan = true;

        while (jalan) {
            obj.tampilMenu();
            int pilih = obj.inputPilihan();

            switch (pilih) {
                case 1:
                    obj.inputData();
                    break;
                case 2:
                    obj.tampilData();
                    break;
                case 3:
                    obj.ringkasan();
                    break;
                case 4:
                    System.out.println("Terima kasih. Total data: " + obj.jumlahData);
                    jalan = false;
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
        }
    }
    }