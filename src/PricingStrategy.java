// Strategy interface


// This abstract interface defines the contract that all
// concrete strategies must follow
public interface PricingStrategy {

    // method for calculate price ticket.
    double calculatePrice(double basePrice);

    // method for get name ticket.
    String getName();

}
