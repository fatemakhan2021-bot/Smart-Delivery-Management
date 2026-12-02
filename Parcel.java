public abstract class Parcel {
    private String trackingId;
    private String receiverName;
    private String destinationCity;
    private double weightKg;
    private String status;

    public Parcel(String trackingId, String receiverName, String destinationCity, double weightKg) {
        this.trackingId = trackingId;
        this.receiverName = receiverName;
        this.destinationCity = destinationCity;
        this.weightKg = weightKg;
        this.status = "In-Transit (Hub Processing)";
    }

    public abstract double calculateDeliveryCharge();

    public String getTrackingId() { return trackingId; }
    public String getReceiverName() { return receiverName; }
    public String getDestinationCity() { return destinationCity; }
    public double getWeightKg() { return weightKg; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
          }
