import java.util.ArrayList;

public class Cart
{
    private ArrayList<Product> products;
    public Cart(){
        this.products = new ArrayList<>();
    }
    public void addProduct(Product p){
        products.add(p);
    }
    public void removeProduct(String name)
    {
        for (int i = 0; i < products.size(); i++)
        {
            if (products.get(i).getName().equals(name)){
                products.remove(i);
                return;
            }
        }
    }
    public double getTotal()
    {
        double total = 0;
        for (Product product : products){
            total += product.getPrice();
        }
        return total;
    }
    public void printCart()
    {
        System.out.println("=== Корзина ===");
        for (int i = 0; i < products.size(); i++){
            System.out.println((i + 1) + ". " + products.get(i));
        }
        System.out.println("Итого: " + getTotal() + " руб.");
    }
}