public class Client {

    public static void main(String[] args){

        double basePrice = 10000.0;

        Context context = new Context(new PremiumPricingStrategy());
        double finalPrice = context.performCalculatePrice(basePrice);

        String name = context.performGetName();
        System.out.println("Strategy: " + name);
        System.out.println("Final price: " + finalPrice);

    }
}
