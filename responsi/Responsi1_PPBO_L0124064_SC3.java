package responsi;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;

public class Responsi1_PPBO_L0124064_SC3 {
    private static final Scanner sc = new Scanner(System.in);

    public static void run(Mobil mobil) {
        assert mobil != null : "Mobil tidak boleh null saat menjalankan menu";
        boolean running = true;
        while (running) {
            System.out.println("\n=== Menu Bengkel Mobil ===");
            System.out.println("1. Lihat spesifikasi mobil");
            System.out.println("2. Pilih Engine");
            System.out.println("3. Pilih ECU");
            System.out.println("4. Pilih Tire");
            System.out.println("5. Pilih BodyKit");
            System.out.println("6. Pilih Exhaust");
            System.out.println("7. Tambah part baru ke file txt");
            System.out.println("8. Simpan konfigurasi mobil ke file");
            System.out.println("9. Keluar");
            System.out.print("Pilih (1-9): ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        mobil.display();
                        break;
                    case "2":
                        chooseEngine(mobil);
                        break;
                    case "3":
                        chooseECU(mobil);
                        break;
                    case "4":
                        chooseTire(mobil);
                        break;
                    case "5":
                        chooseBodyKit(mobil);
                        break;
                    case "6":
                        chooseExhaust(mobil);
                        break;
                    case "7":
                        addPartInteractive();
                        break;
                    case "8":
                        saveCarConfig(mobil);
                        break;
                    case "9":
                        running = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak dikenal.");
                }
            } catch (IOException e) {
                System.err.println("I/O error: " + e.getMessage());
            }
        }
    }

    private static void chooseEngine(Mobil mobil) throws IOException {
        assert mobil != null : "mobil tidak boleh null";
        List<Responsi1_PPBO_L0124064_SC2.Engine> engines = Responsi1_PPBO_L0124064_SC2.readEngines("Engine.txt");
        if (engines.isEmpty()) {
            System.out.println("Tidak ada data engine (cek Engine.txt)");
            return;
        }
        System.out.println("Pilih Engine:");
        for (int i = 0; i < engines.size(); i++) {
            Responsi1_PPBO_L0124064_SC2.Engine e = engines.get(i);
            System.out.printf("%d. %s - Rp %.0f - %d HP (%s)\n", i+1, e.getName(), e.getPrice(), e.getHp(), e.getTipeMesin());
        }
        System.out.print("Nomor pilihan: ");
        int idx = readIntChoice(1, engines.size());
        assert idx >= 1 && idx <= engines.size() : "index engine di luar jangkauan";
        Responsi1_PPBO_L0124064_SC2.Engine chosen = engines.get(idx-1);
        mobil.setEngine(chosen.getName());
        mobil.setBHP(chosen.getHp());
        // jika sudah ada ECU, terapkan efek ECU
        if (mobil.getECU() != null) {
            // cari ECU yang dipilih di file
            List<Responsi1_PPBO_L0124064_SC2.ECU> ecus = Responsi1_PPBO_L0124064_SC2.readECUs("ECU.txt");
            for (Responsi1_PPBO_L0124064_SC2.ECU ecu : ecus) {
                if (ecu.getName().equals(mobil.getECU())) {
                    applyEcuEffect(mobil, ecu);
                    break;
                }
            }
        }
        System.out.println("Engine diterapkan: " + chosen.getName());
    }

    private static void chooseECU(Mobil mobil) throws IOException {
        assert mobil != null : "mobil tidak boleh null";
        List<Responsi1_PPBO_L0124064_SC2.ECU> ecus = Responsi1_PPBO_L0124064_SC2.readECUs("ECU.txt");
        if (ecus.isEmpty()) {
            System.out.println("Tidak ada data ECU (cek ECU.txt)");
            return;
        }
        System.out.println("Pilih ECU:");
        for (int i = 0; i < ecus.size(); i++) {
            Responsi1_PPBO_L0124064_SC2.ECU e = ecus.get(i);
            System.out.printf("%d. %s - Rp %.0f - +%.1f%% HP\n", i+1, e.getName(), e.getPrice(), e.getTambahHpPersen());
        }
        System.out.print("Nomor pilihan: ");
        int idx = readIntChoice(1, ecus.size());
        assert idx >= 1 && idx <= ecus.size() : "index ecu di luar jangkauan";
        Responsi1_PPBO_L0124064_SC2.ECU chosen = ecus.get(idx-1);
        mobil.setECU(chosen.getName());
        applyEcuEffect(mobil, chosen);
        System.out.println("ECU diterapkan: " + chosen.getName());
    }

    private static void applyEcuEffect(Mobil mobil, Responsi1_PPBO_L0124064_SC2.ECU ecu) {
        int baseHp = mobil.getBHP();
        double added = baseHp * (ecu.getTambahHpPersen() / 100.0);
        int newHp = (int) Math.round(baseHp + added);
        mobil.setBHP(newHp);
    }

    private static void chooseTire(Mobil mobil) throws IOException {
        assert mobil != null : "mobil tidak boleh null";
        List<Responsi1_PPBO_L0124064_SC2.Tire> tires = Responsi1_PPBO_L0124064_SC2.readTires("Tire.txt");
        if (tires.isEmpty()) {
            System.out.println("Tidak ada data Tire (cek Tire.txt)");
            return;
        }
        System.out.println("Pilih Tire:");
        for (int i = 0; i < tires.size(); i++) {
            Responsi1_PPBO_L0124064_SC2.Tire t = tires.get(i);
            System.out.printf("%d. %s - Rp %.0f\n", i+1, t.getName(), t.getPrice());
        }
        System.out.print("Nomor pilihan: ");
        int idx = readIntChoice(1, tires.size());
        assert idx >= 1 && idx <= tires.size() : "index tire di luar jangkauan";
        Responsi1_PPBO_L0124064_SC2.Tire chosen = tires.get(idx-1);
        mobil.setTire(chosen.getName());
        System.out.println("Tire diterapkan: " + chosen.getName());
    }

    private static void chooseBodyKit(Mobil mobil) throws IOException {
        assert mobil != null : "mobil tidak boleh null";
        List<Responsi1_PPBO_L0124064_SC2.BodyKit> kits = Responsi1_PPBO_L0124064_SC2.readBodyKits("BodyKit.txt");
        if (kits.isEmpty()) {
            System.out.println("Tidak ada data BodyKit (cek BodyKit.txt)");
            return;
        }
        System.out.println("Pilih BodyKit:");
        for (int i = 0; i < kits.size(); i++) {
            Responsi1_PPBO_L0124064_SC2.BodyKit k = kits.get(i);
            System.out.printf("%d. %s - Rp %.0f\n", i+1, k.getName(), k.getPrice());
        }
        System.out.print("Nomor pilihan: ");
        int idx = readIntChoice(1, kits.size());
        assert idx >= 1 && idx <= kits.size() : "index bodykit di luar jangkauan";
        Responsi1_PPBO_L0124064_SC2.BodyKit chosen = kits.get(idx-1);
        mobil.setBodyKit(chosen.getName());
        System.out.println("BodyKit diterapkan: " + chosen.getName());
    }

    private static void chooseExhaust(Mobil mobil) throws IOException {
        assert mobil != null : "mobil tidak boleh null";
        List<Responsi1_PPBO_L0124064_SC2.Exhaust> exhausts = Responsi1_PPBO_L0124064_SC2.readExhausts("Exhaust.txt");
        if (exhausts.isEmpty()) {
            System.out.println("Tidak ada data Exhaust (cek Exhaust.txt)");
            return;
        }
        System.out.println("Pilih Exhaust:");
        for (int i = 0; i < exhausts.size(); i++) {
            Responsi1_PPBO_L0124064_SC2.Exhaust e = exhausts.get(i);
            System.out.printf("%d. %s (%s) - Rp %.0f\n", i+1, e.getName(), e.getTipeKnalpot(), e.getPrice());
        }
        System.out.print("Nomor pilihan: ");
        int idx = readIntChoice(1, exhausts.size());
        assert idx >= 1 && idx <= exhausts.size() : "index exhaust di luar jangkauan";
        Responsi1_PPBO_L0124064_SC2.Exhaust chosen = exhausts.get(idx-1);
        mobil.setExhaust(chosen.getName());
        System.out.println("Exhaust diterapkan: " + chosen.getName());
    }

    private static void addPartInteractive() throws IOException {
        System.out.println("Tambah part ke file mana?");
        System.out.println("1. Tire (format: Nama,Harga)");
        System.out.println("2. ECU (format: Nama,Harga,TambahHpPersen)");
        System.out.println("3. Engine (format: Nama,Harga,JumlahSilinder,TipeMesin,HP)");
        System.out.println("4. BodyKit (format: Nama,Harga)");
        System.out.println("5. Exhaust (format: Nama,TipeKnalpot,Harga)");
        System.out.print("Pilih (1-5): ");
        String c = sc.nextLine().trim();
        String file = null;
        String sample = null;
        switch (c) {
            case "1": file = "Tire.txt"; sample = "ContohTire,150000"; break;
            case "2": file = "ECU.txt"; sample = "ContohECU,250000,10"; break;
            case "3": file = "Engine.txt"; sample = "ContohEngine,500000,4,Inline,220"; break;
            case "4": file = "BodyKit.txt"; sample = "ContohBody,200000"; break;
            case "5": file = "Exhaust.txt"; sample = "ContohExhaust,Stainless,175000"; break;
            default:
                System.out.println("Pilihan tidak valid.");
                return;
        }
        System.out.println("Masukkan data (format tepat). Contoh: " + sample);
        System.out.print("> ");
        String dataLine = sc.nextLine().trim();
        if (dataLine.isEmpty()) {
            System.out.println("Tidak ada data ditambahkan.");
            return;
        }
        Path p = Paths.get(file);
        Files.write(p, (dataLine + System.lineSeparator()).getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        System.out.println("Data berhasil ditambahkan ke " + file);
    }

    private static void saveCarConfig(Mobil mobil) throws IOException {
        String out = String.format("%s,%s,%d,%s,%s,%s,%s", mobil.getNama(), mobil.getEngine(), mobil.getBHP(), mobil.getTire(), mobil.getECU(), mobil.getBodyKit(), mobil.getExhaust());
        Path p = Paths.get("garage.txt");
        Files.write(p, (out + System.lineSeparator()).getBytes(), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        System.out.println("Konfigurasi mobil disimpan ke garage.txt");
    }

    private static int readIntChoice(int min, int max) {
        while (true) {
            String s = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v < min || v > max) throw new NumberFormatException();
                return v;
            } catch (NumberFormatException ex) {
                System.out.print("Masukkan angka antara " + min + " dan " + max + ": ");
            }
        }
    }
}
