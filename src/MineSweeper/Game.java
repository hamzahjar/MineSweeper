package MineSweeper;


import processing.core.*;

public class Game extends PApplet 
{

	//Declares a variable board of type Board.
    Board board;

    /**
     * Settings for the board.
     */
    public void settings() 
    {
    	
    	//Sets the size of the window to be 846x576 pixels.
        size(846, 576);
    
    }

    /**
     * Creates the board.
     */
    public void setup() 
    {
        
    	//Creates the board, for PApplet and in game difficulty 1, easy mode.
    	board = new Board(this, 1);
    
    }

    /**
     * Draws the board on the window.
     */
    public void draw() 
    {
    	
    	//Makes the background white.
        background(255);
        
        //Draws the board (another draw() in the Board.java class).
        board.draw();
    
    }

    /**
     * Checks for when the mouse is pressed.
     */
    public void mousePressed() 
    {
    	
    	//Handles when a mouse is clicked on the board, and whether is a right click (for flagging).
    	board.handleMouseClick(mouseX, mouseY, mouseButton == RIGHT);
    
    }
    
}