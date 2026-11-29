import java.util.Scanner;

public class BioskopWithScanner15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama;
        int baris, kolom, menu;
        int jumlahBaris = 4;
        int jumlahKolom = 2;

        String[][] penonton = new String[jumlahBaris][jumlahKolom];

        while (true) {
            System.out.println("\nMENU BIOSKOP");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu (1-3): ");

            if (!input.hasNextInt()) {
                System.out.println("Input harus berupa angka (1-3)!");
                input.nextLine();
                continue;
            }
            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("Masukkan Nama: ");
                    nama = input.nextLine();

                    while (true) {
                        System.out.print("Masukkan Baris (1-" + jumlahBaris + "): ");
                        if (!input.hasNextInt()) {
                            System.out.println("Baris harus berupa angka!");
                            input.nextLine();
                            continue;
                        }
                        baris = input.nextInt();

                        System.out.print("Masukkan Kolom (1-" + jumlahKolom + "): ");
                        if (!input.hasNextInt()) {
                            System.out.println("Kolom harus berupa angka!");
                            input.nextLine();
                            continue;
                        }
                        kolom = input.nextInt();
                        input.nextLine();

                        if (baris < 1 || baris > jumlahBaris || kolom < 1 || kolom > jumlahKolom) {
                            System.out.println("Warning: Nomor baris atau kolom kursi tidak tersedia! Silakan masukkan kembali.");
                            continue;
                        }

                        if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi pada baris " + baris + " kolom " + kolom
                                    + " sudah terisi oleh " + penonton[baris - 1][kolom - 1]
                                    + "! Silakan masukkan baris dan kolom kembali.");
                            continue;
                        }

                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Data penonton berhasil disimpan di baris " + baris + ", kolom " + kolom + ".");
                        break;
                    }
                    break;

                case 2:
                    System.out.println("\nDAFTAR PENONTON");
                    for (int i = 0; i < penonton.length; i++) {
                        System.out.print("Baris " + (i + 1) + ": ");
                        for (int j = 0; j < penonton[i].length; j++) {
                            String isiKursi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                            System.out.print(isiKursi);
                            if (j < penonton[i].length - 1) {
                                System.out.print(" | ");
                            }
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih. Program selesai.");
                    input.close();
                    return;

                default:
                    System.out.println("Pilihan menu tidak valid! Silakan pilih 1, 2, atau 3.");
                    break;
            }
        }
    }
}