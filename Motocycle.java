class Motorcycle extends Vehicle {

    public Motorcycle(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void accelerate() {
        System.out.println("Motorcycle is accelerating fast!");
    }

    @Override
    void stop() {
        System.out.println("Motorcycle is stopping.");
    }

    @Override
    void gas() {
        System.out.println("Motorcycle uses petrol.");
    }
}
