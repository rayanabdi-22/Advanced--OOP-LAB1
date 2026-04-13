class Bus extends Vehicle {

    public Bus(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void accelerate() {
        System.out.println("Bus is accelerating slowly.");
    }

    @Override
    void stop() {
        System.out.println("Bus is stopping.");
    }

    @Override
    void gas() {
        System.out.println("Bus uses diesel.");
    }
}
