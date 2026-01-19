public static void main(String[] args) {
    int n = 5;
    // Loop mulai dari n (5) turun ke 1
    for (int i = n; i >= 1; i--) {
        for (int j = 1; j <= i; j++) {
            System.out.print("* ");
        }
        System.out.println();
    }
}