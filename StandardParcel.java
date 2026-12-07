public class StandardParcel extends Parcel {

    public StandardParcel(String trackingId, String receiverName, String destinationCity, double weightKg) {
        super(trackingId, receiverName, destinationCity, weightKg);
    }

    public double calculateDeliveryCharge() {
        double baseCharge;
        if (getDestinationCity().equalsIgnoreCase("Sylhet")) {
            baseCharge = 60.0;
        } else {
            baseCharge = 120.0;
        }
        return baseCharge + (getWeightKg() * 20.0);
    }
}
