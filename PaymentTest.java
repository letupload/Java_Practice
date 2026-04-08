abstract class Payment {
     protected double amount; 
    
    Payment(double amount) {
        this.amount = amount;
    }

    abstract void Pay();
}

class UPI extends Payment {
     UPI(double amount) {
        super(amount);
    }   
    void Pay() {
        System.out.println("Payment done using UPI");
    }
}

class CC extends Payment {
        CC(double amount) {
            super(amount);
        }
    
    void Pay() {
        System.out.println("Payment done using Credit Card");
    }
}

class Cash extends Payment {
    Cash(double amount) {
        super(amount);
    }
    void Pay() {
        System.out.println("Payment done using Cash");
    }
}

public class PaymentTest {
    public static void main(String[] args) {
        Payment p = new UPI(100.0);
        p.Pay();

        Payment c = new CC(200.0);
        c.Pay();

        Payment cash = new Cash(300.0);
        cash.Pay();
    }
}