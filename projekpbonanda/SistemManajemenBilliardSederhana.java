package lib.projectNanda;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class SistemManajemenBilliardSederhana {

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();
        Scanner input = new Scanner(System.in);

        List<String> jenisMejaList = new ArrayList<>();
        List<Double> tarifList = new ArrayList<>();

        jenisMejaList.add("Standar");
        tarifList.add(20000.0);

        jenisMejaList.add("VIP");
        tarifList.add(35000.0);

        jenisMejaList.add("Eksklusif");
        tarifList.add(50000.0);

        try {
            System.out.println("===== SISTEM MANAJEMEN BILLIARD =====");

            System.out.print("Masukkan Nama Anda : ");
            String nama = input.nextLine();

            System.out.print("Masukkan Umur Anda : ");
            int umur = input.nextInt();
            if (umur <= 0) {
                throw new IllegalArgumentException("Umur harus lebih dari 0");
            }

            System.out.print("Masukkan Durasi Bermain (jam) : ");
            double durasi = input.nextDouble();
            if (durasi <= 0) {
                throw new IllegalArgumentException("Durasi harus lebih dari 0 jam");
            }

            System.out.println("\nPilih Tipe Meja:");
            for (int i = 0; i < jenisMejaList.size(); i++) {
                System.out.println((i + 1) + ". "
                        + jenisMejaList.get(i)
                        + " - Rp " + tarifList.get(i) + " / jam");
            }

            System.out.print("Pilihan (1/2/3): ");
            int pilihan = input.nextInt();

            if (pilihan < 1 || pilihan > jenisMejaList.size()) {
                throw new IllegalArgumentException("Pilihan meja tidak valid");
            }

            String jenisMeja = jenisMejaList.get(pilihan - 1);
            double tarifPerJam = tarifList.get(pilihan - 1);

            TransaksiBilliard transaksi =
                    new TransaksiBilliard(nama, umur, durasi, jenisMeja, tarifPerJam);

            System.out.println();
            System.out.println(transaksi.getRingkasan());

        } catch (InputMismatchException e) {
            System.out.println("ERROR: Input harus berupa angka!");
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("ERROR Sistem: " + e.getMessage());
        } finally {
            long endTime = System.currentTimeMillis();
            System.out.println("\nWaktu Eksekusi : " + (endTime - startTime) + " ms");
            input.close();
        }
    }
}
