public class FragileParcel extends Parcel {

    public FragileParcel(String trackingId, String receiverName, String destinationCity, double weightKg) {
        super(trackingId, receiverName, destinationCity, weightKg);
    }

    public double calculateDeliveryCharge() {
        double baseCharge;
        if (getDestinationCity().equalsIgnoreCase("Sylhet")) {
            baseCharge = 80.0;
        } else {
            baseCharge = 150.0;
        }
        double safetyFee = 50.0;
        return baseCharge + (getWeightKg() * 25.0) + safetyFee;
    }
}
