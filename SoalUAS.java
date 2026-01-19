public static void main(String[] args) {
    int n = 5;
    int i, j;

    // Lengkapi kode berikut :
    for (i = 0; i < n; i++) {           // Loop untuk mengatur baris
        for (j = 0; j <= i; j++) {      // Loop untuk mencetak angka di setiap baris
            System.out.print(j + " ");
        }
        System.out.println();           // Pindah ke baris baru
    }
}