import java.util.Scanner;

public class NilaiKelompok22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 1;
        double rataTertinggi = 0;
        int kelompokTertinggi = 0;

        
        while(i <= 2) {
            System.out.println("Kelompok " + i);
            System.out.println();
            
            int totalNilai = 0;
            for(int j=1;j<=5;j++){
                System.out.print("Nilai dari kelompok penilai " + j + " = ");
                int nilai = sc.nextInt();
                totalNilai += nilai;    
                j++;
            }

            double rataNilai = totalNilai / 5.0;
            if (rataNilai > rataTertinggi) {
                rataTertinggi = rataNilai;
                kelompokTertinggi = i;
            }
            i++;

            System.out.println("Rata-rata Nilai Kelompok " + i + " = " + rataNilai);
             System.out.println("\nKelompok dengan rata-rata tertinggi adalah Kelompok " + kelompokTertinggi + " dengan nilai " + rataTertinggi);
        }

        
    }
}
