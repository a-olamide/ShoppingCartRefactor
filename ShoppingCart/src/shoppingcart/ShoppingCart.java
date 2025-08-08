package shoppingcart;

import products.Product;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ShoppingCart {
    private final List<CartLine> cartLines = new ArrayList<>();

    public void performAction(Product product, ShoppingCartAction action) {
        switch (action) {
            case ADD -> addProduct(product);
            case REMOVE -> removeProduct(product);
            case PRINT -> printCart();
        }
    }
    private void addProduct(Product product) {
        for (CartLine line : cartLines) {
            if (line.getProduct().getProductnumber().equals(product.getProductnumber())) {
                line.setQuantity(line.getQuantity() + 1);
                return;
            }
        }
        cartLines.add(new CartLine(product, 1));
    }

    private void removeProduct(Product product) {
        Iterator<CartLine> cartLineIterator = cartLines.iterator();
        while (cartLineIterator.hasNext()) {
            CartLine line = cartLineIterator.next();
            if (line.getProduct().getProductnumber().equals(product.getProductnumber())) {
                if (line.getQuantity() > 1) {
                    line.setQuantity(line.getQuantity() - 1);
                } else {
                    cartLineIterator.remove();
                }
                return;
            }
        }
    }

    private void printCart() {
        System.out.println("Contents of the shopping cart:");
        for (CartLine line : cartLines) {
            System.out.printf("%d %s %s %.2f%n",
                    line.getQuantity(),
                    line.getProduct().getProductnumber(),
                    line.getProduct().getDescription(),
                    line.getProduct().getPrice());
        }
        System.out.printf("Total price = %.2f%n", getTotalPrice());
    }

    private double getTotalPrice() {
        return cartLines.stream()
                .mapToDouble(line -> line.getProduct().getPrice() * line.getQuantity())
                .sum();
    }

}
