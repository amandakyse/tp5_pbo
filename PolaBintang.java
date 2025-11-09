package tp5_pbo;

public class PolaBintang {
    public static void main(String[] args) {
        int n = 5; // jumlah baris

        System.out.println("Half Triangle:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("\nFull Triangle:");
        for (int i = 1; i <= n; i++) {
            // spasi di kiri
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            // bintang di tengah
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}