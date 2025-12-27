package stream_methods;
import java.util.*;
class Product{
	int id;
	String name;
	int price;
	Product(int id,String name,int price){
		this.id=id;
		this.name=name;
		this.price=price;
	}
	
}

public class MapDemo {
	public static void main(String[] args) {
		List<Product> products=Arrays.asList(
				new Product(1,"watch",1000),
				new Product(2,"handbag",1200),
				new Product(3,"lipstick",400),
				new Product(4,"earpods",1300),
				new Product(5,"keychain",200),
				new Product(6,"perfume",700)
				);
		/* Filter the products whose price is greater than or equal to 1000

           For those selected products, apply a discount of ₹50

          Display only the products name and the discounted price.*/
		
	}
	

}
