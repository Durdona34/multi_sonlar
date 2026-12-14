
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Boshlang'ich sonni kiriting: ");
        int start = scanner.nextInt();

        System.out.print("Tugash sonini kiriting: ");
        int end = scanner.nextInt();

        System.out.println("\n1. Barcha natijalar");
        System.out.println("2. Faqat juft natijalar");
        System.out.println("3. Faqat toq natijalar");

        System.out.print("Tanlovingizni kiriting: ");
        int choice = scanner.nextInt();

        System.out.println("\n========== KO'PAYTIRISH JADVALI ==========");

        // Ichma-ich sikllar
        for (int i = start; i <= end; i++) {

            System.out.println("\n" + i + " sonining jadvali:");
            System.out.println("--------------------------------");

            for (int j = 1; j <= 10; j++) {

                int natija = i * j;

                if (choice == 1) {
                    System.out.printf("%d x %d = %d%n", i, j, natija);
                }
                else if (choice == 2 && natija % 2 == 0) {
                    System.out.printf("%d x %d = %d%n", i, j, natija);
                }
                else if (choice == 3 && natija % 2 != 0) {
                    System.out.printf("%d x %d = %d%n", i, j, natija);
                }
            }
        }

        if (choice < 1 || choice > 3) {
            System.out.println("Noto'g'ri tanlov!");
        }

        scanner.close();
    }
}
