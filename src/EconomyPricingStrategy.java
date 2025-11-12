
// Concrete Strategy

// Each concrete strategy encapsulates a
// specific approach to solving the problem containing all
// necessary logic and state management for its particular
// algorithm variant.
public class EconomyPricingStrategy implements PricingStrategy{

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice;
    }

    @Override
    public String getName() {
        return "Economy";
    }
}
