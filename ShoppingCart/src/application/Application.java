package application;
import products.Product;
import shoppingcart.ShoppingCart;
import shoppingcart.ShoppingCartAction;


public class Application {

	public static void main(String[] args) {
		ShoppingCart cart = new ShoppingCart();
		Product product1 = new Product("A123", 100.0, "TV");
		cart.performAction(product1, ShoppingCartAction.ADD);
		Product product2 = new Product("A665", 75.0, "MP3 Player");
		cart.performAction(product2,ShoppingCartAction.ADD);
		Product product3 = new Product("A665", 75.0, "MP3 Player");
		cart.performAction(product3,ShoppingCartAction.ADD);
		
		cart.performAction(null,ShoppingCartAction.PRINT);
		
		cart.performAction(product3,ShoppingCartAction.REMOVE);
		cart.performAction(product2,ShoppingCartAction.REMOVE);
		
		cart.performAction(null,ShoppingCartAction.PRINT);

	}

}
