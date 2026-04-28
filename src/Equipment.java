public class Equipment {
    private String assetCode;
    private String description;
    private double purchasePrice;

    public Equipment() {
        assetCode = "N/A";
        description = "Unknown";
        purchasePrice = 0.0;
    }

    public Equipment(String assetCode,String description,double purchasePrice){
        this.assetCode=assetCode,
        this.description=description;
        this.purchasePrice=purchasePrice;
    }

    public String getAssetCode() {
        return assetCode;
    }

    public String getDescription() {
        return description;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public String toString() {
        return "Assetcode: " + assetCode + "\nDescription: " + description + "\nPurchase price: R" + purchasePrice;

    }

}