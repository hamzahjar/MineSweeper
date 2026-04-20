package MineSweeper;

import processing.core.PApplet;
import processing.core.PConstants;

public class Tile 
{
	
	//Initialize variables for PApplet, row and columns, Tile size, if a tile is a bomb, set revealed and flagged to false, 
	//pixel position on screen and setting adjacent mines to 0.
    private PApplet p;
    private int row, col;
    private int size;
    private boolean isMine;
    private boolean revealed = false;
    private boolean flagged = false;
    private int x, y;
    int adjacentMines = 0;

    /**
     * Constructor class for a tile.
     * 
     * @param p PApplet.
     * @param row Which row it is located in.
     * @param col Which column it is located in.
     * @param size The size of the tile in pixels
     * @param isMine If it is a mine.
     */
    public Tile(PApplet p, int row, int col, int size, boolean isMine) 
    {
    	
    	//Set the variables of p, row, col, size, and isMine to the same ones as the ones in the class.
        this.p = p;
        this.row = row;
        this.col = col;
        this.size = size;
        this.isMine = isMine;
        
    }

    /**
     * Draw the things inside.
     * 
     * @param offsetX OffsetX is how away from the corner the board starts in the X direction.
     * @param offsetY OffsetY is how away from the corner the board starts in the Y direction.
     */
    public void draw(int offsetX, int offsetY) 
    {
    	
    	//Where the specific tile is at in pixels for X and Y.
        x = offsetX + col * size;
        y = offsetY + row * size;

        //If the tile is revealed.
        if (revealed) 
        {
        	
        	//If its a mine.
            if (isMine) 
            {
            	
            	//Make the background dark grey (for just the bomb tile).
                p.fill(100);
                
            } 
            
            //If it isnt a bomb.
            else 
            {
            	
            	//Make the background of the tile light grey.
                p.fill(200);
            }
            
        } 
        
        //If the tile isnt revealed.
        else 
        {
        	
        	//Make the tile cover  colour grey.
            p.fill(150);
            
        }

        
        //Actually draw the tile with no outline, the exact size and location of the specific tile, with the colour from the 
        //before if statements.
        p.stroke(0);
        p.rect(x, y, size, size);

        //If it isnt revealed and is flagged.
        if (flagged && !revealed) 
        {
        	
        	//Make the actual flag by drawing the line/pole first, then making the flag itself with a red rectangle.
            p.fill(255, 255, 0);
            p.line(x + size / 9 * 3, y + size / 8 * 2, x + size / 9 * 3, y + size / 8 * 6);
            p.fill(255, 0, 0);
            p.rect(x + size / 9 * 3, y + size / 8 * 2, size / 8 * 3, size / 8 * 2);
            
        }

        //If its revealed and is a mine.
        if (revealed && isMine) 
        {
        	
        	//Make the bombs visuals. Start off with the main black circle, with a black rectangle on top. then a fuse with a red circle 
        	//to make it look active. then finish off witha white circle inside the bomb and a black elipse to make a highlight on the bomb.
            p.fill(0);
            p.ellipse(x + size / 2, y + size / 8 * 5 - 1, size / 2, size / 2);
            p.fill(0);
            p.rect(x + size / 8 * 3, y + size / 4 + 2, size / 4, size / 4);
            p.line(x + size / 2, y + size / 4 + 2, x + size / 2, y + size / 6);
            p.fill(255, 0, 0);
            p.ellipse(x + size / 2, y + size / 6, size / 10, size / 10);
            p.fill(255, 255, 255);
            p.ellipse(x + size / 2, y + size / 8 * 5 - 1, size / 2-3, size / 2-3);
            p.fill(0);
            p.ellipse(x + size / 2 + 3, y + size / 8 * 5 - 1, size / 2-3, size / 2);
            
        }

        //If its revealed and there is no bombs but there are adjacent bombs.
        if (revealed && !isMine && adjacentMines > 0) 
        {
        	
        	//If there is 1 adjacent bomb.
        	if(adjacentMines == 1)
        	{
        		
        		//Write out the number 1 in the colour blue, and make sure its in the center.
            	p.fill(0, 0, 255);
                p.textAlign(PConstants.CENTER, PConstants.CENTER);
                p.textSize(size/2);
                p.text(adjacentMines, x + size / 2, y + size / 2);
                
        	}            
        	
        	//If there are 2 adjacent bombs.
        	else if(adjacentMines == 2)
        	{
        		
        		//Write out the number 2 in the colour green, and make sure its in the center.
            	p.fill(0, 128, 0);
                p.textAlign(PConstants.CENTER, PConstants.CENTER);
                p.textSize(size/2);
                p.text(adjacentMines, x + size / 2, y + size / 2);
                
        	}
        	
        	//If there are 3 adjacent bombs.
        	else if(adjacentMines == 3)
        	{
        		
        		//Write out the number 3 in the colour red, and make sure its in the center.
            	p.fill(255, 0, 0); 
                p.textAlign(PConstants.CENTER, PConstants.CENTER);
                p.textSize(size/2);
                p.text(adjacentMines, x + size / 2, y + size / 2);
                
        	}
        	
        	//If there are 4 adjacent bombs.
        	else if(adjacentMines == 4)
        	{
        		
        		//Write out the number 4 in the colour navy, and make sure its in the center.
            	p.fill(0, 0, 128);
                p.textAlign(PConstants.CENTER, PConstants.CENTER);
                p.textSize(size/2);
                p.text(adjacentMines, x + size / 2, y + size / 2);
                
        	}
        	
        	//If there are 5 adjacent bombs.
        	else if(adjacentMines == 5)
        	{
        		
        		//Write out the number 5 in the colour maroon, and make sure its in the center.
            	p.fill(128, 0, 0);
                p.textAlign(PConstants.CENTER, PConstants.CENTER);
                p.textSize(size/2);
                p.text(adjacentMines, x + size / 2, y + size / 2);
                
        	}
        	
        	//If there are 6 adjacent bombs.
        	else if(adjacentMines == 6)
        	{
        		
        		//Write out the number 6 in the colour cyan, and make sure its in the center.
            	p.fill(0, 255, 255);
                p.textAlign(PConstants.CENTER, PConstants.CENTER);
                p.textSize(size/2);
                p.text(adjacentMines, x + size / 2, y + size / 2);
                
        	}
        	
        	//If there are 7 adjacent bombs.
        	else if(adjacentMines == 7)
        	{
        		
        		//Write out the number 7 in the colour black, and make sure its in the center.
            	p.fill(0);
                p.textAlign(PConstants.CENTER, PConstants.CENTER);
                p.textSize(size/2);
                p.text(adjacentMines, x + size / 2, y + size / 2);
                
        	}
        	
        	//If there are 8 adjacent bombs.
        	else if(adjacentMines == 8)
        	{
        		
        		//Write out the number 8 in the colour dark grey, and make sure its in the center.
            	p.fill(64, 64, 64);
                p.textAlign(PConstants.CENTER, PConstants.CENTER);
                p.textSize(size/2);
                p.text(adjacentMines, x + size / 2, y + size / 2);
                
        	}

        }
        
    }

    /**
     * Finds out if the mouse is inside a specific tile.
     * 
     * @param mx The mouse's X coordinate.
     * @param my The mouse's Y coordinate.
     * @param offsetX The offset of the whole board in the X direction.
     * @param offsetY The offset of the whole board in the Y direction.
     * @return True or False depending on if the mouse is inside the tile or not.
     */
    public boolean isInside(int mx, int my, int offsetX, int offsetY) 
    {
    	
    	//Finds the exact pixel of the tile.
        int tileX = offsetX + col * size;
        int tileY = offsetY + row * size;
        
        //Return true if the mouse's X and Y coordinates are located in the tile.
        return mx >= tileX && mx < tileX + size && my >= tileY && my < tileY + size;
    }

    /**
     * Toggles the flag on or off depenending on its state.
     * 
     * <p>
     * 
     * If the flag is not toggled, the flag will toggle if this method is called, 
     * and if the flag is toggled , the flag will untoggle if the method is called.
     */
    public void toggleFlag() 
    {
    	
    	//If the tile is not revealed.
        if (!revealed) 
        {
        	
        	//Switch the state of the flagged variable from true -> false or false -> true.
            flagged = !flagged;
            
        }
        
    }

    /**
     * Reveals the tile.
     */
    public void reveal() 
    {
    	
    	//If the tile is not flagged.
        if (!flagged) 
        {
        	
        	//Sets the reveal variable to true, leading to the tile being revealed by the other code.
            revealed = true;
            
        }
        
    }

    /**
     * Finds out if a tile is flagged.
     * 
     * @return Returns true or false based on the flagged variable.
     */
    public boolean isFlagged() 
    {
    	
    	//Return the flagged variable.
        return flagged;
    
    }

    /**
     * Finds out if a tile is revealed.
     * 
     * @return Returns true or false based on the revealed variable.
     */
    public boolean isRevealed() 
    {
    	
    	//Return the revealed variable.
        return revealed;
        
    }

    /**
     * Finds out if a tile is a mine.
     * 
     * @return Returns true or false based on the isMine variable.
     */
    public boolean isMine() 
    {
    	
    	//Return the isMine variable.
        return isMine;
        
    }

    /**
     * Set the adjacent mines variable based off the count from the Board Class.
     * 
     * @param count The amount of adjacent bombs for a specific tile.
     */
    public void setAdjacentMines(int count) 
    {
    	
    	//Set adjacent mines equal to count.
        adjacentMines = count;
        
    }
    
    /**
     * Set the state of a tile to be either a mine or not.
     * 
     * @param isMine A true or false variable to set to a tile.
     */
    public void setMine(boolean isMine) 
    {
    	
    	//The isMine variable in th class is set to the boolean given when the method is called.
        this.isMine = isMine;
        
    }

    
    /**
     * Resets the tile to its original state (no flag or reveal).
     */
    public void resetReveal() 
    {
    	
    	//Sets the revealed variable to false.
        this.revealed = false;
        
        //Sets the flagged variable to false.
        this.flagged = false;
        
    }

}
