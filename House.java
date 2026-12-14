public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address;
    private boolean forSale;
    private int bedrooms;
    private int squareFootage;
    //create a default constructor
private House() {
        address = "308 Negra Arroyo Lane, Albuquerque, New Mexico 87104";
        forSale = "true";
        bedrooms = "4";
        squareFootage = 1910;
    }
    //create a constructor
    public House(String address, boolean forSale, int bedrooms, int squareFootage) {

    }
    //create 4 accessors/"Getters"
    public String getAddress() {
        return address;
    }
    public boolean getForSale() {
        return forSale;
    }
    public int getbedrooms() {
        return bedrooms;
    }
    public int getSqft() {
        return squareFootage;
    }
    //create 4 mutators/"Setters"
    public void setAddress() {
        address = "Pickle";
    }
    public void setForSale() {
        forSale = false;
    }
    public void setBedrooms() {
        bedrooms = 6;
    }
    public void setSqft() {
        squareFootage = 7;
    }
    //create a toString method
    public String toString(String address) {
        String sale;
        if (forSale == true) {
            sale = "for sale";
        }
        else {
            sale = "not for sale";
        }
        System.out.println(address + "is" + sale + "and" + squareFootage + "square feet" + "with" + bedrooms + "bedrooms");
    }
    //create a .equals method
    public void equalsMethod() {
        if (address.equals("pickle") {
            System.out.println("lmao");
        }
    }
    //public int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
}