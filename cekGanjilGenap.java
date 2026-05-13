import java.util.Scanner;
public class cekGanjilGenap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int angka = 0;
       
        System.out.print("Masukkan angka: ");
        angka = sc.nextInt();

        isGanjil(angka);
        sc.close();
    }

    static boolean isGanjil(int angka) {
        if (angka % 2 == 0) {
            System.out.println("Angka " + angka + " adalah genap.");
            return true;
        } else {
            System.out.println("Angka " + angka + " adalah ganjil.");
            return false;
        }
    }
}
