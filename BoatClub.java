import java.util.HashSet;
/**
 * Question 1(b)
 * This class produces the BoatClass object that will be used
 * to hold and track a collection of boats for a boat club.
 *
 * @author Ryan Le Roux
 * @version 1.0
 */
public class BoatClub
{
    //Question 1(b)(i) part 1
    private HashSet<Boat> boats;

    /**
     * Question 1(b)(i) part 2
     * The constructor creates BoatClub objects and initialises
     * an empty HashSet<> object that later will contain
     * Boat objects.
     */
    public BoatClub()
    {
        boats = new HashSet<>();
    }
    
    
    /**
     * Question 1(b)(ii)
     * This method allows addition of a new boat object 
     * to the HashSet 'boats'.
     * 
     * @param newBoat input the boat object to be added to 'boats'
     */
    public void addBoat(Boat newBoat)
    {
        boats.add(newBoat);
    }
    
    /**
     * Helper method
     
    public void createBoats()
    {
        boat1 = new Boat(60, 60);
        boat2 = new Boat(100, 100);
        boat3 = new Boat(200, 200);
        
        addBoat(boat1);
        addBoat(boat2);
        addBoat(boat3);
    }
    */
    
    /**
     * Question 1(b)(iii)
     * This method displays a list of boats, one
     * per line using the Boat class' custom toString
     * method as opposed to the Object super class'
     * toString method, the former being chosen at run-time.
     */
    public void displayBoats()
    {
        for(Boat nextBoat : boats)
        {
            System.out.println(nextBoat.toString());
        }
    }
    
}