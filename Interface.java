package module2;

/*
 * Interface in Java:
 * An interface is a contract that defines abstract methods.
 * A class implements the interface and provides method bodies.
 *
 * This example uses a food delivery app style scenario:
 * - Payment
 * - Tracking
 */

// Interface 1
interface Payment {
    void pay(double amount);
}

// Interface 2
interface Tracker {
    void trackOrder(String orderId);
}

// Class implementing both interfaces
class FoodOrder implements Payment, Tracker {

    public void pay(double amount) {
        System.out.println("Payment successful: Rs. " + amount);
    }

    public void trackOrder(String orderId) {
        System.out.println("Tracking order ID: " + orderId);
        System.out.println("Order is out for delivery.");
    }
}

public class Interface {
    public static void main(String[] args) {
        FoodOrder order = new FoodOrder();

        order.pay(249.50);
        order.trackOrder("FD1025");
    }
}