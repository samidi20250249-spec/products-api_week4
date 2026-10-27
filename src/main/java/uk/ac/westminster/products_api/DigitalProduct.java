package uk.ac.westminster.products_api;

// A DigitalProduct IS-A Product: it is a product that is downloaded.
// It only declares what is NEW. id, name and price are inherited from Product.
public class DigitalProduct extends Product {

    private String downloadUrl;
    private double fileSizeMB;

    // no-arg constructor - Jackson needs this to build an object from JSON
    public DigitalProduct() {
    }

    public DigitalProduct(Long id, String name, double price,
                          String downloadUrl, double fileSizeMB) {
        super(id, name, price);   // MUST be the first statement
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }
}