public class Main {
    public static void main(String[] args) {

        Sedan sedan = new Sedan("Toyota", 60);

        sedan.displayInfo();

        // Overriding
        sedan.accelerate();

        // Overloading
        sedan.accelerate(20);

        sedan.startEngine();
        sedan.honk();
        sedan.stop();
        sedan.gas();
    }
}
