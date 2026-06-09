package engine;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeMap;

public class orderBook {
    private TreeMap<Double , Queue<Order>> buyOrders = new  TreeMap<>(Collections.reverseOrder());
    private TreeMap<Double, Queue<Order>> sellOrders = new TreeMap<>();


    public void addOrder(Order order){
        TreeMap<Double , Queue<Order>> book = order.getSide() == Side.BUY ? buyOrders : sellOrders;


        book.computeIfAbsent(order.getPrice(), k -> new LinkedList<>()) .add(order);
      
    }

    public void match() {
    while (!buyOrders.isEmpty() && !sellOrders.isEmpty()) {
        double bestBuy  = buyOrders.firstKey();
        double bestSell = sellOrders.firstKey();

        if (bestBuy >= bestSell) {
            Queue<Order> buyQueue  = buyOrders.get(bestBuy);
            Queue<Order> sellQueue = sellOrders.get(bestSell);

            Order buyOrder  = buyQueue.poll();
            Order sellOrder = sellQueue.poll();

            System.out.println("TRADE EXECUTED: " + buyOrder + 
                               " matched with " + sellOrder);

            if (buyQueue.isEmpty())  buyOrder.remove(bestBuy);
            if (sellQueue.isEmpty()) sellOrder.remove(bestSell);
        } else {
            break;
        }
    }
}


    
}
