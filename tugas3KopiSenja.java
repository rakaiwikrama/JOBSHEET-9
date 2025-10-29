import java.util.Scanner;

public class tugas3KopiSenja {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Jumlah cabang kafe: ");
        int jumlahCabang = scan.nextInt();

        System.out.println("\n=== scan Penjualan Per Cabang ===");

        int totalPelanggan = 0;
        int totalItem = 0;

        for (int i = 1; i <= jumlahCabang; i++) {
            System.out.println("\n--- Cabang " + i + " ---");
            System.out.print("Jumlah pelanggan: ");
            int jumlahPelanggan = scan.nextInt();

            int totalItemCabang = 0;
            for (int j = 1; j <= jumlahPelanggan; j++) {
                System.out.print("- Pelanggan " + j + " memesan berapa item? ");
                int item = scan.nextInt();
                totalItemCabang += item;
            }

            System.out.println("Cabang " + i + ":");
            System.out.println("- Pelanggan: " + jumlahPelanggan + " orang");
            System.out.println("- Item terjual: " + totalItemCabang);

            totalPelanggan += jumlahPelanggan;
            totalItem += totalItemCabang;
        }

        System.out.println("\nTotal seluruh Cabang:");
        System.out.println("Pelanggan: " + totalPelanggan + " orang");
        System.out.println("Item terjual: " + totalItem + " item");

    }
}
