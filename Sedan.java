class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void accelerate() {
        System.out.println("Sedan is accelerating smoothly.");
    }

    // Overloading
    void accelerate(int increase) {
        speed += increase;
        System.out.println("Sedan speed increased to " + speed);
    }

    @Override
    void stop() {
        System.out.println("Sedan is stopping.");
    }

    @Override
    void gas() {
        System.out.println("Sedan uses petrol.");
    }

    @Override
    public void startEngine() {
        System.out.println("Sedan engine started.");
    }

    @Override
    public void honk() {
        System.out.println("Sedan honks: Beep Beep!");
    }
}
