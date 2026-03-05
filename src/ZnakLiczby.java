import java.util.Scanner;

/**
 * 7. Wzorując się na przykładzie 4, napisz program ZnakLiczby, który po wprowadzeniu
 * przez użytkownika liczby zaklasyfikuje tę licbę jako:
 * • ujemną
 * • zerową
 * • dodatnią
 */

public class ZnakLiczby {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Proszę podać liczbę:");
        int n = sc.nextInt();
        String nazwa;
        if(n == 0) nazwa = "zerowa";
        else if(n > 0) nazwa = "dodatnia";
        else nazwa = "ujemna";
        System.out.println("Tę liczbę " + n + " zaklasyfikowana jako " + nazwa + ".");
    }
}