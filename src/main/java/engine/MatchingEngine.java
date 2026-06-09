package engine;

public class MatchingEngine{
    private OrderBook orderBook = new OrderBook();


    public void processOrder(Order order){
        System.out.println("Recived :" + order);
        orderBook.addOrder(order);
        orderBook.match();
    }
}
