public class Main {
    public static void main(String[] args) {

        System.out.println("Simulação G/G/1/5");
        Simulator sim1 = new Simulator(1, 5, 12345);
        sim1.start();

        System.out.println("\n=============================\n");

        System.out.println("Simulação G/G/2/5");
        Simulator sim2 = new Simulator(2, 5, 12345);
        sim2.start();
    }
}