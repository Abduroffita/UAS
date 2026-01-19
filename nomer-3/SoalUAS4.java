public class SoalUAS4 {

    public static void main(String[] args) {
        
        int n = 5;
        int i, j, s;
        
        for (i = 0; i < n; i++) {
            // 1. Loop untuk mencetak SPASI
            // Jumlah spasi berkurang seiring bertambahnya baris
            for (s = 0; s < n - i - 1; s++) {
                System.out.print(" "); 
            }
            
            // 2. Loop untuk mencetak ANGKA
            for (j = 0; j <= i; j++) {
                System.out.print(j);
            }
            
            // Pindah baris
            System.out.println();
        }
    }
}