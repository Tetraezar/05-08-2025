import java.util.Scanner;

public class BelanjaBarangTetra {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nama Barang: ");
        String NamaBarang1 = input.nextLine();
        System.out.println("Masukkan Harga Barang: ");
        double HargaBarang1 = input.nextDouble();
        System.out.println("Masukkan Nama Barang: ");
        String NamaBarang2 = input.next();
        System.out.println("Masukkan Harga Barang: ");
        double HargaBarang2 = input.nextDouble();

        System.out.println("=======================");
        System.out.println( "Barang Yang Dibeli : "+NamaBarang1);
        System.out.println( "Harga : "+HargaBarang1);
        System.out.println( "Barang Yang Dibeli : "+NamaBarang2);
        System.out.println( "Harga : "+HargaBarang2);

    }
    
}
