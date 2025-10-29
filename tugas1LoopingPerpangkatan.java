import java.util.Scanner;   

public class tugas1LoopingPerpangkatan {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Masukkan nilai : ");
        int p = scn.nextInt();
        for(int n = 1;n<=p; n++) {
            int jumlah = 0;
            System.out.print("n = " + n + " -> jumlah kuadrat = ");

            for(int i = 1; i <= n; i++) {
                int kuadrat = i * i;   
                jumlah += kuadrat;
                System.out.print(kuadrat);
                if(i < n) {
                    System.out.print(" + ");
                }
            }

            System.out.println(" = " + jumlah);
        }
    };
}
