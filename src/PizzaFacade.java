class PizzaFacade {
    private DoughMaker dough = new DoughMaker();
    private SauceMaker sauce = new SauceMaker();
    private ToppingAdder toppings = new ToppingAdder();
    private Oven oven = new Oven();

    void makePizza() {
        dough.prepareDough();
        sauce.addSauce();
        toppings.addToppings();
        oven.bakePizza();
        System.out.println("Pizza is ready! 🍕");
    }
}
