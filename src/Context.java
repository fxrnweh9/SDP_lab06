

// The Context acts as the intermediary between client code and
// strategy implementations It maintains a reference to the current
// strategy object.
public class Context {

    private PricingStrategy pricingStrategy;


    public Context(PricingStrategy pricingStrategy){
        this.pricingStrategy = pricingStrategy;
    }

    public void setPricingStrategy (PricingStrategy pricingStrategy){
        this.pricingStrategy = pricingStrategy;
    }


    public double performCalculatePrice (double baseprice){
        return pricingStrategy.calculatePrice(baseprice);
    }

    public String performGetName(){
        return pricingStrategy.getName();
    }

}
