import java.util.Arrays;

public class Order {

    public String customer;
    public Product[] basket;

    public Order(String customer, Product[] backet) {
        this.customer = customer;
        this.basket = backet;
    }

    @Override
    public String toString() {
        return "Клиент - " + customer + "Корзина клиента - " + Arrays.toString(basket);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Order order = (Order) o;
        if (customer == null) {
            if (order.customer != null) return false;
        } else if (!customer.equals(order.customer)) {
            return false;
        }

        if (basket == null) {
            return order.basket == null;
        }
        if (order.basket == null) return false;
        if (basket.length != order.basket.length) return false;
        for (int i = 0; i < basket.length; i++) {
            Product product1 = basket[i];
            Product product2 = order.basket[i];

            if (product1 == null) {
                if (product2 != null) return false;
            } else {
                if (!product1.equals(product2)) return false;
            }
        }
        return true;
    }
}
