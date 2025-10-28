import java.util.Scanner;

public class Task {
    public static void main(String[] args) {
        
        Scanner myObj = new Scanner(System.in);
        int nilai;

        System.out.print("Masukan Nilai= ");
        nilai = myObj.nextInt();

        if (nilai <= 100 && nilai > 75 ) {
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak Lulus");
        }


    }
}
