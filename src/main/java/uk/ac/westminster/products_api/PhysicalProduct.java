package uk.ac.westminster.products_api;

// A PhysicalProduct IS-A Product because it has an id, a name and a price like every product - it is just shipped in a box.
// A ShoppingCart would NOT pass this test: a cart is not a product, it HAS products (HAS-A = a field, not extends).
public class PhysicalProduct extends Product {

    private double weightKg;
    private String dimensions;

    // (a) empty no-arg constructor for Jackson
    public PhysicalProduct() {
    }

    // (b) full constructor
    public PhysicalProduct(Long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price);   // MUST be the first statement
        this.weightKg = weightKg;
        this.dimensions = dimensions;
    }

    // (c) getters
    public double getWeightKg() {
        return weightKg;
    }

    public String getDimensions() {
        return dimensions;
    }
}