
public class Bioskop15 {
    public static void main(String[] args) {
        String[][] penonton = new String[4][2];

        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana";

        System.out.println(penonton[0][0] + " dan " + penonton[0][1]);
        System.out.println(penonton[1][0] + " dan " + penonton[1][1]);
        System.out.println(penonton[2][0] + " dan " + penonton[2][1]);
        System.out.println(penonton[3][0] + " dan " + penonton[3][1]);

        System.out.println(penonton.length);
        System.out.println(penonton[0].length);
        System.out.println(penonton[1].length);
        System.out.println(penonton[2].length);
        System.out.println(penonton[3].length);

        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Baris ke-" + (i + 1));
            for (int j = 0; j < penonton[i].length; j++) {
                System.out.print(penonton[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Penonton Pada baris ke 3");

        for (String i : penonton[2]) {
            System.out.println(i);
        }
    }
}