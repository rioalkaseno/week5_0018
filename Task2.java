import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        
        Scanner myObj = new Scanner(System.in);
        int nilaiInggris, nilaiMtk, fisika;

        System.out.print("Masukan Nila MTK= ");
        nilaiMtk = myObj.nextInt();

        System.out.print("Masukan Nilai Inggris= ");
        nilaiInggris = myObj.nextInt();

        System.out.print("Masukan Nilai Fisika= ");
        fisika = myObj.nextInt();

        if (nilaiMtk == 75 && nilaiInggris != 75 ) {
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak Lulus lulus");
        }

        if (nilaiInggris > 90 || fisika < 75 ) {
            System.out.println("Anda Pintar");
        } else {
            System.out.println("Harus Lebih Belajar");
        }
     


    }
}
