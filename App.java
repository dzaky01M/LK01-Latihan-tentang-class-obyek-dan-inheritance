public class App {
    public static void main(String[] args) {
        BujurSangkar bs = new BujurSangkar("Bujur Sangkar", 4);
        bs.info();
        System.out.println("Luas: " + bs.luas());

        System.out.println();

        Lingkaran ling = new Lingkaran("Lingkaran", 7);
        ling.info();
        System.out.println("Luas: " + ling.luas());
    }
}
