import java.util.Scanner;

public class GajiLemburArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array gaji pokok per golongan
        // Index 0 -> Golongan A
        // Index 1 -> Golongan B
        // Index 2 -> Golongan C
        int[] gajiGolongan = {5_000_000, 6_500_000, 9_500_000};

        // Array persen lembur (dalam persen, bukan desimal)
        // Index 0 -> 30%
        // Index 1 -> 32%
        // Index 2 -> 34%
        // Index 3 -> 36%
        // Index 4 -> 38%
        int[] persenLembur = {30, 32, 34, 36, 38};

        // ===== Input =====
        System.out.print("Masukkan Golongan (A/B/C): ");
        String gol = input.nextLine().trim().toUpperCase();

        System.out.print("Masukkan Jam Lembur (>= 0): ");
        int jamLembur = input.nextInt();

        if (jamLembur < 0) {
            System.out.println("Jam lembur tidak boleh negatif.");
            input.close();
            return;
        }

        // ===== Tentukan index golongan di array gaji =====
        int indexGolongan;
        if (gol.equals("A")) {
            indexGolongan = 0;
        } else if (gol.equals("B")) {
            indexGolongan = 1;
        } else if (gol.equals("C")) {
            indexGolongan = 2;
        } else {
            System.out.println("Golongan tidak valid. Gunakan A, B, atau C.");
            input.close();
            return;
        }

        int gajiPokok = gajiGolongan[indexGolongan];

        // ===== Tentukan index lembur di array persenLembur =====
        int indexLembur;
        if (jamLembur == 0) {
            indexLembur = -1; // tidak lembur
        } else if (jamLembur == 1) {
            indexLembur = 0; // 30%
        } else if (jamLembur == 2) {
            indexLembur = 1; // 32%
        } else if (jamLembur == 3) {
            indexLembur = 2; // 34%
        } else if (jamLembur == 4) {
            indexLembur = 3; // 36%
        } else {
            indexLembur = 4; // >=5 jam -> 38%
        }

        // ===== Hitung gaji lembur =====
        double gajiLembur = 0;
        if (indexLembur == -1) {
            gajiLembur = 0;  // tidak lembur
        } else {
            int persen = persenLembur[indexLembur];
            // konversi persen ke desimal, misal 30 -> 0.30
            double faktor = persen / 100.0;
            // sesuai soal: persen lembur diambil dari gaji pokok sesuai golongan
            gajiLembur = gajiPokok * faktor;
        }

        double totalPenghasilan = gajiPokok + gajiLembur;

        // ===== Output =====
        System.out.println("\n===== RINCIAN GAJI KARYAWAN =====");
        System.out.println("Golongan          : " + gol);
        System.out.println("Gaji Pokok        : Rp " + String.format("%,.0f", (double)gajiPokok));
        System.out.println("Jam Lembur        : " + jamLembur + " jam");
        System.out.println("Gaji Lembur       : Rp " + String.format("%,.0f", gajiLembur));
        System.out.println("---------------------------------");
        System.out.println("Total Penghasilan : Rp " + String.format("%,.0f", totalPenghasilan));

        input.close();
    }
}
