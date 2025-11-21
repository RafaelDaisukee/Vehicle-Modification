package responsi;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Responsi1_PPBO_L0124064_SC2 {

    // ---------- Models ----------
    public static class Tire {
        private final String name;
        private final double price;

        public Tire(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
    }

    public static class ECU {
        private final String name;
        private final double price;
        private final double tambahHpPersen;

        public ECU(String name, double price, double tambahHpPersen) {
            this.name = name;
            this.price = price;
            this.tambahHpPersen = tambahHpPersen;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
        public double getTambahHpPersen() { return tambahHpPersen; }
    }

    public static class Engine {
        private final String name;
        private final double price;
        private final int jumlahSilinder;
        private final String tipeMesin;
        private final int hp;

        public Engine(String name, double price, int jumlahSilinder, String tipeMesin, int hp) {
            this.name = name;
            this.price = price;
            this.jumlahSilinder = jumlahSilinder;
            this.tipeMesin = tipeMesin;
            this.hp = hp;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
        public int getJumlahSilinder() { return jumlahSilinder; }
        public String getTipeMesin() { return tipeMesin; }
        public int getHp() { return hp; }
    }

    public static class BodyKit {
        private final String name;
        private final double price;

        public BodyKit(String name, double price) {
            this.name = name;
            this.price = price;
        }

        public String getName() { return name; }
        public double getPrice() { return price; }
    }

    public static class Exhaust {
        private final String name;
        private final String tipeKnalpot;
        private final double price;

        public Exhaust(String name, String tipeKnalpot, double price) {
            this.name = name;
            this.tipeKnalpot = tipeKnalpot;
            this.price = price;
        }

        public String getName() { return name; }
        public String getTipeKnalpot() { return tipeKnalpot; }
        public double getPrice() { return price; }
    }

    // ---------- Helpers ----------
    private static String[] splitCsv(String line) {
        return line.split("\\s*,\\s*");
    }

    // ---------- File readers ----------
    public static List<Tire> readTires(String filePath) throws IOException {
        assert filePath != null && !filePath.isEmpty() : "filePath untuk readTires tidak boleh null/empty";
        List<Tire> list = new ArrayList<>();
        Path p = Paths.get(filePath);
        try (BufferedReader br = Files.newBufferedReader(p)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = splitCsv(line);
                assert parts.length >= 2 : "Format Tire harus: Nama,Harga -> " + line;
                try {
                    String name = parts[0];
                    double price = Double.parseDouble(parts[1]);
                    list.add(new Tire(name, price));
                } catch (NumberFormatException e) {
                    System.err.println("Skipping invalid Tire line: " + line);
                }
            }
        }
        return list;
    }

    public static List<ECU> readECUs(String filePath) throws IOException {
        assert filePath != null && !filePath.isEmpty() : "filePath untuk readECUs tidak boleh null/empty";
        List<ECU> list = new ArrayList<>();
        Path p = Paths.get(filePath);
        try (BufferedReader br = Files.newBufferedReader(p)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = splitCsv(line);
                assert parts.length >= 3 : "Format ECU harus: Nama,Harga,TambahHpPersen -> " + line;
                try {
                    String name = parts[0];
                    double price = Double.parseDouble(parts[1]);
                    double tambahHp = Double.parseDouble(parts[2]);
                    list.add(new ECU(name, price, tambahHp));
                } catch (NumberFormatException e) {
                    System.err.println("Skipping invalid ECU line: " + line);
                }
            }
        }
        return list;
    }

    public static List<Engine> readEngines(String filePath) throws IOException {
        assert filePath != null && !filePath.isEmpty() : "filePath untuk readEngines tidak boleh null/empty";
        List<Engine> list = new ArrayList<>();
        Path p = Paths.get(filePath);
        try (BufferedReader br = Files.newBufferedReader(p)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = splitCsv(line);
                assert parts.length >= 5 : "Format Engine harus: Nama,Harga,JumlahSilinder,TipeMesin,HP -> " + line;
                try {
                    String name = parts[0];
                    double price = Double.parseDouble(parts[1]);
                    int jumlahSilinder = Integer.parseInt(parts[2]);
                    String tipeMesin = parts[3];
                    int hp = Integer.parseInt(parts[4]);
                    list.add(new Engine(name, price, jumlahSilinder, tipeMesin, hp));
                } catch (NumberFormatException e) {
                    System.err.println("Skipping invalid Engine line: " + line);
                }
            }
        }
        return list;
    }

    public static List<BodyKit> readBodyKits(String filePath) throws IOException {
        assert filePath != null && !filePath.isEmpty() : "filePath untuk readBodyKits tidak boleh null/empty";
        List<BodyKit> list = new ArrayList<>();
        Path p = Paths.get(filePath);
        try (BufferedReader br = Files.newBufferedReader(p)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = splitCsv(line);
                assert parts.length >= 2 : "Format BodyKit harus: Nama,Harga -> " + line;
                try {
                    String name = parts[0];
                    double price = Double.parseDouble(parts[1]);
                    list.add(new BodyKit(name, price));
                } catch (NumberFormatException e) {
                    System.err.println("Skipping invalid BodyKit line: " + line);
                }
            }
        }
        return list;
    }

    public static List<Exhaust> readExhausts(String filePath) throws IOException {
        assert filePath != null && !filePath.isEmpty() : "filePath untuk readExhausts tidak boleh null/empty";
        List<Exhaust> list = new ArrayList<>();
        Path p = Paths.get(filePath);
        try (BufferedReader br = Files.newBufferedReader(p)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] parts = splitCsv(line);
                assert parts.length >= 3 : "Format Exhaust harus: Nama,TipeKnalpot,Harga -> " + line;
                try {
                    String name = parts[0];
                    String tipeKnalpot = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    list.add(new Exhaust(name, tipeKnalpot, price));
                } catch (NumberFormatException e) {
                    System.err.println("Skipping invalid Exhaust line: " + line);
                }
            }
        }
        return list;
    }

}
