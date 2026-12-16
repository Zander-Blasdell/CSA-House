/*  Name: Zander Blasdell
    Assignment: House Project Midterm
    Date: 12/14/2026
 */

public class HouseRunner
{
    public static void main(String[] args)
    {
        
        //create 3 house objects (one with default values)
        House defaultHouse = new House();
        House modernHouse = new House("742 Evergreen Terrace, Springfield", true, 3, 2150);
        House cottage = new House("12 Maple Creek Rd, Knoxville, TN 37919", false, 2, 1340);
        //compare two houses to each other and print the result
        boolean areSameHouse = defaultHouse.equals(modernHouse);
        System.out.println("Are defaultHouse and modernHouse equal? " + areSameHouse);
        //print one of the houses' instance variables
        System.out.println("Modern house bedrooms: " + modernHouse.getBedrooms());
        System.out.println("Modern house address: " + modernHouse.getAddress());
        //change an instance variable for one of the houses
        cottage.setForSale(true);
        cottage.setBedrooms(3);
        System.out.println("Updated cottage bedrooms: " + cottage.getBedrooms());
        //print one of the houses' descriptions
    System.out.println(cottage.toString());

    }
}

/* Question 1: Methods and Control Structures—
* You’ll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You’ll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/