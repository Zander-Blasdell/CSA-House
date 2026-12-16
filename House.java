public class House {
    // 4 instance variables
    private String address;
    private boolean forSale;
    private int bedrooms;
    private int squareFootage;

    // Default constructor (public so HouseRunner can call it)
    public House() {
        this.address = "308 Negra Arroyo Lane, Albuquerque, New Mexico 87104";
        this.forSale = true;
        this.bedrooms = 4;
        this.squareFootage = 1910;
    }

    // Parameterized constructor
    public House(String address, boolean forSale, int bedrooms, int squareFootage) {
        this.address = address;
        this.forSale = forSale;
        this.bedrooms = bedrooms;
        this.squareFootage = squareFootage;
    }

    // Accessors ("Getters")
    public String getAddress() {
        return address;
    }

    public boolean isForSale() {
        return forSale;
    }

    public boolean getForSale() {
        return forSale;
    }

    public int getBedrooms() {
        return bedrooms;
    }

    public int getSqft() {
        return squareFootage;
    }

    // Mutators ("Setters")
    public void setAddress(String address) {
        this.address = address;
    }

    public void setForSale(boolean forSale) {
        this.forSale = forSale;
    }

    public void setBedrooms(int bedrooms) {
        this.bedrooms = bedrooms;
    }

    public void setSqft(int squareFootage) {
        this.squareFootage = squareFootage;
    }

    @Override
    public String toString() {
        String saleStatus = forSale ? "for sale" : "not for sale";
        return address + " is " + saleStatus + " and " + squareFootage
                + " square feet with " + bedrooms + " bedrooms";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof House)) {
            return false;
        }
        House other = (House) obj;
        return this.bedrooms == other.bedrooms
                && this.squareFootage == other.squareFootage
                && this.forSale == other.forSale
                && this.address.equalsIgnoreCase(other.address);
    }
}