public static void main(String[] args) {
    int n = 5;
    for (int i = 1; i <= n; i++) {
        // Mencetak spasi di awal baris
        for (int j = n - i; j > 0; j--) {
            System.out.print(" ");
        }
        // Mencetak bintang
        for (int k = 1; k <= i; k++) {
            System.out.print("* ");
        }
        System.out.println();
    }
}