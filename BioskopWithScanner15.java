import java.util.Scanner;

public class BioskopWithScanner15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String nama, next;
        int baris, kolom;

        String[][] penonton = new String[4][2];

        while (true) {
            System.out.println("Masukan Nama: ");
            nama = input.nextLine();

            System.out.println("Masukan Baris: ");
            baris = input.nextInt();
            System.out.println("Masukan kolom: ");
            kolom = input.nextInt();
            input.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.println("input penonton lainnya? (y/n)");
            next = input.nextLine();

            if (next.equalsIgnoreCase("n")) {
                break;
            }
        }

        input.close();
    }
}
