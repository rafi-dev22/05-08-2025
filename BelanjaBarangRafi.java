import java.util.Scanner;

public class BelanjaBarangRafi {

public static void main(String[] args) {

     //membuat scanner baru
        Scanner input = new Scanner (System.in);
        System.out.println("Masukan Nama Barang 1");
        String namabarang1 = input.nextLine();
        System.out.println("Masukan Nama Barang 2");
        String namabarang2 = input.next();

        System.out.println("Masukan Harga Barang 1");
        double hargabarang1 = input.nextDouble();

        System.out.println("Masukan Harga Barang 2");
        double hargabarang2 = input.nextDouble();

        System.out.println("...................");
        System.out.println("nama: "+namabarang1);
        System.out.println("nama: "+namabarang2);
        System.out.println("harga: "+hargabarang1);
        System.out.println("harga: "+hargabarang2);
    
}   
}
