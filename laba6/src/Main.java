
import java.util.Scanner;

public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.print("n=");
    int n = in.nextInt();
    double s = 0.0;
    for (int k = 1; k <= n; k++) {
        s = s + 1.0 / (4 * k - 1);
    }
    System.out.printf("При n=%d,S=%,6f%n", n,s);
}



