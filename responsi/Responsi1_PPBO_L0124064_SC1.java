package responsi;

    class Mobil{
        private String Nama;
        private String engine;
        private int BHP;
        private String tire;
        private String ECU;
        private String BodyKit;
        private String Exhaust;

        public Mobil(String Nama){
                assert Nama != null && !Nama.isEmpty() : "Nama mobil tidak boleh kosong";
                this.Nama = Nama;
            this.BHP = 105;
            this.engine = "Stock";
            this.tire = "Normal Road Tire";
            this.ECU = null;
            this.BodyKit = null;
            this.Exhaust = null;
        }

        public String getNama(){
            return Nama;
        }

        public String getEngine(){
            return engine;
        }

        public int getBHP(){
            return BHP;
        }

        public String getTire(){
            return tire;
        }

        public String getECU(){
            return ECU;
        }

        public String getBodyKit(){
            return BodyKit;
        }

        public String getExhaust(){
            return Exhaust;
        }

        public void setNama(String Nama){
            this.Nama = Nama;
        }

        public void setEngine(String engine){
            this.engine = engine;
        }

        public void setBHP(int BHP){
            this.BHP = BHP;
        }

        public void setTire(String tire){
            this.tire = tire;
        }

        public void setECU(String ECU){
            this.ECU = ECU;
        }

        public void setBodyKit(String BodyKit){
            this.BodyKit = BodyKit;
        }

        public void setExhaust(String Exhaust){
            this.Exhaust = Exhaust;
        }

        public void display() {
            System.out.println("Nama: " + Nama);
            System.out.println("Engine: " + engine);
            System.out.println("Kekuatan Mesin: " + BHP + "BHP");
            System.out.println("Tire: " + tire);
            System.out.println("ECU: " + ECU);

            char Grade;
            if (BHP > 130) {
                Grade = 'A';
            } else if (BHP > 100 && BHP <= 130) { 
                Grade = 'B';
            } else if (BHP <= 100) { 
                Grade = 'C';
            } else{
                Grade = 'C';
            }
            System.out.println("Grade Mobil Anda : " + Grade);
            
        }
        
    }

public class Responsi1_PPBO_L0124064_SC1 {
    public static void main(String[] args) {
        Mobil mobil = new Mobil("MyCar");
        try {
            Responsi1_PPBO_L0124064_SC3.run(mobil);
        } catch (Exception e) {
            System.err.println("Terjadi kesalahan: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
