class SportsCar extends Vehicle implements Automobile {

    public SportsCar(String brand, int speed) {
        super(brand, speed);
    }

    @Override
    void accelerate() {
        System.out.println("SportsCar accelerates very fast!");
    }

    @Override
    void stop() {
        System.out.println("SportsCar stopping quickly.");
    }

    @Override
    void gas() {
        System.out.println("SportsCar uses premium fuel.");
    }

    @Override
    public void startEngine() {
        System.out.println("SportsCar engine roars!");
    }

    @Override
    public void honk() {
        System.out.println("SportsCar honks loudly!");
    }
}
