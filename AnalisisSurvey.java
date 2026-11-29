import java.util.Scanner;

public class AnalisisSurvey {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int pertanyaan = 6, responden = 10, i = 0, j = 0, nilai;
        float rataResponden, rataPertanyaan;
        int[][] survey = new int[responden][pertanyaan];
        int[] totalResponden = new int[responden];
        int[] totalPertanyaan = new int[pertanyaan];

        System.out.println("INPUT DATA SURVEY (Nilai 1 - 5)");

        while (i < responden) {
            System.out.println("\nResponden ke-" + (i + 1) + ":");
            j = 0;

            while (j < pertanyaan) {
                System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                nilai = input.nextInt();

                if (nilai < 1 || nilai > 5) {
                    System.out.println("nilai tidak valid");
                } else {
                    survey[i][j] = nilai;
                    totalResponden[i] += nilai;
                    totalPertanyaan[j] += nilai;
                    j++;
                }
            }
            i++;
        }

        System.out.println("\nRATA-RATA NILAI PER RESPONDEN");
        i = 0;
        while (i < responden) {
            rataResponden = (float) totalResponden[i] / pertanyaan;
            System.out.printf("Responden ke-%d : %.2f%n", (i + 1), rataResponden);
            i++;
        }

        System.out.println("\nRATA-RATA NILAI PER PERTANYAAN");
        i = 0;
        while (i < pertanyaan) {
            rataPertanyaan = (float) totalPertanyaan[i] / responden;
            System.out.printf("Pertanyaan ke-%d : %.2f%n", (i + 1), rataPertanyaan);
            i++;
        }

        input.close();
    }
}