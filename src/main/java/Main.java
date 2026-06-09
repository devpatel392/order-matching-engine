package engine;

public class Main {
    public static void main(String[] args) {
        MatchingEngine engine = new MatchingEngine();

        engine.processOrder(new Order(1, Side.BUY,  52.0, 100));
        engine.processOrder(new Order(2, Side.SELL, 48.0, 200));
        engine.processOrder(new Order(3, Side.BUY,  50.0, 150));
        engine.processOrder(new Order(4, Side.SELL, 50.0, 150));
        engine.processOrder(new Order(5, Side.BUY,  49.0, 100));
        engine.processOrder(new Order(6, Side.SELL, 51.0, 100));
    }
}