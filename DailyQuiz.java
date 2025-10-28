import java.util.Scanner;

public class DailyQuiz {
    public static void main(String[] args) {
        
        Scanner myObj = new Scanner(System.in);
       
        double alas, tinggi, luas, keliling, s1, s2, s3;
        
        System.out.print("Masukkan alas segitiga: ");
        alas = myObj.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        tinggi = myObj.nextDouble();

        System.out.print("Masukkan sisi a: ");
        s1 = myObj.nextDouble();

        System.out.print("Masukkan sisi b: ");
        s2 = myObj.nextDouble();

        System.out.print("Masukkan sisi c: ");
        s3 = myObj.nextDouble();

        keliling = s1 + s2 + s3;

        luas = 0.5 * alas * tinggi;

        System.out.println("Luas segitiga = " + luas);
        System.out.println("Keliling segitiga = " + keliling);

        myObj.close();
    }
}