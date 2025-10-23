import java.util.Scanner;

public class TokoSerbaAda {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("TOKO SERBA ADA");
        System.out.println("******************");
        System.out.print("Masukkan Item Barang : ");
        int n = input.nextInt();

        String[] kode = new String[n];
        String[] nama = new String[n];
        int[] harga = new int[n];
        int[] jumlahBeli = new int[n];
        int[] jumlahBayar = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Data ke " + (i + 1));
            System.out.print("Masukkan Kode     : ");
            kode[i] = input.next();

            System.out.print("Masukkan jumlah Beli : ");
            jumlahBeli[i] = input.nextInt();

            switch (kode[i]) {
                case "a001":
                    nama[i] = "Buku";
                    harga[i] = 3000;
                    break;
                case "a002":
                    nama[i] = "Pensil";
                    harga[i] = 4000;
                    break;
                case "a003":
                    nama[i] = "Pulpen";
                    harga[i] = 5000;
                    break;
                default:
                    nama[i] = "Tidak Diketahui";
                    harga[i] = 0;
                    break;
            }

            jumlahBayar[i] = harga[i] * jumlahBeli[i];
        }

        System.out.println("\n\nTOKO SERBA ADA");
        System.out.println("******************");
        System.out.println("No  Kode Barang  Nama Barang   Harga   Jumlah Beli   Jumlah Bayar");
        System.out.println("===============================================================");

        int totalBayar = 0;
        for (int i = 0; i < n; i++) {
            System.out.printf("%-3d %-12s %-12s %-8d %-13d %-10d\n",
                    (i + 1), kode[i], nama[i], harga[i], jumlahBeli[i], jumlahBayar[i]);
            totalBayar += jumlahBayar[i];
        }

        System.out.println("===============================================================");
        System.out.println("Total Bayar\t\t\t\t\t\t" + totalBayar);
        System.out.println("===============================================================");
    }
}
