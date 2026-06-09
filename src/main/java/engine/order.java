package engine;

public class order {
    private long id;
    private Side side;
    private double price;
    private int quantity;

    public order(long id, Side side, double price, int quantity) {
        this.id = id;
        this.side = side;
        this.price = price;
        this.quantity = quantity;

    }

    public long getId(){
        return id;
    }
    public Side getSide(){
        return side;
    }
    public double getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }

    @Override
    public String toString() {
    return "Order{id=" + id + ", side=" + side + ", price=" + price + ", quantity=" + quantity + "}";
    }


}