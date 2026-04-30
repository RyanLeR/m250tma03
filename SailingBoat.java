import java.awt.*;
/**
 * Question 1(c)(i part 1)
 * A sailing boat that can be manipulated and drawn on a canvas.
 *
 * @author Ryan Le Roux
 * @version 1.0
 */
public class SailingBoat extends Boat
{
    private int mastHeight;
    private int mastWidth;

    /**
     * Question 1(c)(i part 2)
     * Constructor for objects of class SailingBoat
     * that expects x and y coordinates for the sail boat
     * 
     * @param childXPosition starting x-coordinate of the sail boat
     * @param childYPosition starting y-coordinate of the sail boat
     */
    public SailingBoat(int childXPosition, 
    int childYPosition, int newMastHeight, int newMastWidth)
    {
        super(childXPosition, childYPosition);

        
        mastHeight = newMastHeight;
        mastWidth = newMastWidth;
    }

    /**
     * Question 1(c)(ii)
     * This method overrides the toString method in
     * this class's super class, 'boat',
     */
    public String toString()
    {
        return super.toString() + " is a sailing " +
        " boat with boatId " + getBoatId();
    }

    /**
     * Question 1(c)(iii)
     * This method overrides the draw() method in the
     * Boat class, but uses draw() from Boat and adds it's
     * own implementation to create layered polygon objects
     * to create a hull and mast.
     */
    public void draw()
    {
        super.draw();
        int x = getXPosition();
        int y = getYPosition();
        if(isVisible()) {
            Canvas canvas = Canvas.getCanvas();
            int[] xpoints = {x+(getLength()/2),x
                +(getLength()/2),x+(getLength()/2)+mastWidth,
                x+(getLength()/2)+mastWidth};
            int[] ypoints = {y,y - mastHeight,y - mastHeight,y};
            canvas.draw(this, getColor(), new Polygon(xpoints, ypoints, 4));
            canvas.wait(10);
        }
    }
    
    /**
     * 
     
    public void draw()
    {
        int x = getXPosition();
        int y = getYPosition();
        int xCentre = getLength()/2;
        if(isVisible()) {
            Canvas canvas = Canvas.getCanvas();
            int[] xpoints = {x,x+xCentre-(mastWidth/2),x+xCentre-(mastWidth/2),x+xCentre+(mastWidth/2),x+xCentre+(mastWidth/2),x+getLength(),x+(getLength()-20), x+20 };
            int[] ypoints = { y,y,y-mastHeight,y-mastHeight,y,y,y+getHeight(),y+getHeight()};
            canvas.draw(this, getColor(), new Polygon(xpoints, ypoints, 8));
            canvas.wait(10);
        }
    }
    */
}