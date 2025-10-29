import java.util.Scanner;

public class PersegiAngka {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai n (minimal 3): ");
        int n = input.nextInt();

        if (n < 3) {
            System.out.println("Nilai n minimal 3!");
            return;
        }

        // Perulangan baris
        for (int i = 1; i <= n; i++) {
            // Perulangan kolom
            for (int j = 1; j <= n; j++) {
                // Jika berada di tepi (baris pertama, baris terakhir, kolom pertama, kolom terakhir)
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print(n + " ");
                } else {
                    System.out.print("  "); // dua spasi untuk jarak yang sama
                }
            }
            System.out.println();
        }

        input.close();
    }
}
