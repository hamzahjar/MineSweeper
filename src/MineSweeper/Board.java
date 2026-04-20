package MineSweeper;

import processing.core.PApplet;

public class Board 
{
	
	//Initialize variables for the PApplet, the game difficulty, a 2-D array of tile objects, tile size, 
	//and the start of the grid at x and y (0,0).
    private PApplet p;
    private int GameDifficulty = 1;
    private Tile[][] tiles;
    private int tileSize;
    private int gridX = 0;
    private int gridY = 0;

    //Initializes variables for the buttons, the start of the top button, the width and height, and the
    //text that is written on both buttons.
    private int buttonX = 616;
    private int buttonY = 20;
    private int buttonW = 200;
    private int buttonH = 75;
    private String buttonText1 = "Change Difficulty";
    private String buttonText2 = "New Game";

    //Booleans for when the game is over and when the game is won.
    private boolean gameOver = false;
    private boolean gameWon = false;

    //A number of how many times the user put down a flag, aswell as how many flags are limited per board
    //depends on game difficulty.
    private int flagLimit = 0;
    private int flagsUsed = 0;

    //Boolean to check if the mines have been generated (I dont want the game to end by chance on the 
    //first click, i want every game to give a chance).
    private boolean minesGenerated = false;

    /**
     * Runs when you create a board.
     * 
     * @param p PApplet.
     * @param GD Game difficulty, can be 1 for easy or 2 for hard.
     */
    public Board(PApplet p, int GD) 
    {
    	
    	//Assign the p in this class to the p in this constructor.
        this.p = p;
        
    	//Assign the GameDifficulty to whats in GD.
        GameDifficulty = GD;
        
        //Generates the board.
        generateBoard();
        
    }

    
    /**
     * Generates your full board.
     */
    public void generateBoard() 
    {
    	
    	//Resets the gameOver and gameWon to reset the game.
        gameOver = false;
        gameWon = false;
        
        //Resets the flags used to 0.
        flagsUsed = 0;
        
        //Reset mine generation on the new board.
        minesGenerated = false;

        //If the game difficulty is easy.
        if (GameDifficulty == 1) 
        {
        	
        	//Tile size in pixels is 64.
            tileSize = 64;
            
            //New 2-D array to be 9x9.
            tiles = new Tile[9][9];
            
            //Flag limit to be 10 on easy.
            flagLimit = 10;
            
            //Create the tiles with no mines on it yet.
            createTilesNoMines(9, 9);
            
        } 
        
        //If the game difficulty is hard.
        else if (GameDifficulty == 2) 
        {
        	
        	//Tile size in pixels is 36.
            tileSize = 36;
            
            //New 2-D array to be 16x16.
            tiles = new Tile[16][16];
            
            //Flag limit to be 40 on hard.
            flagLimit = 40;
            
            //Create the tiles with no mines on it yet.
            createTilesNoMines(16, 16);
           
        }

    }

    /**
     * Creates the tiles of the board with no bombs generated yet.
     * 
     * @param rows How many rows there are in the board.
     * @param cols How many columns there are in the board.
     */
    private void createTilesNoMines(int rows, int cols)
    {
    	
    	//Nested for loops to reach all the locations in the 2-D array.
        for (int i = 0; i < rows; i++) 
        {
        	
            for (int j = 0; j < cols; j++) 
            {
            	
            	//Creates a tile at every location with the tileSize, and flase for being a bomb (for now).
                tiles[i][j] = new Tile(p, i, j, tileSize, false);
                
            }
            
        }
        
    }

   
    /**
     * Calculates all the adjacent mines.
     */
    private void calculateAdjacentMines() 
    {
    	
    	//Counts the number of tiles in the rows, and columns.
        int rows = tiles.length;
        int cols = tiles[0].length;

        //Nested for loops to check all tiles.
        for (int i = 0; i < rows; i++) 
        {
        	
            for (int j = 0; j < cols; j++) 
            {
            	
            	//Set count equal to 0.
                int count = 0;
                
                //Nested for loops to go through all 8 tiles around a tile.
                for (int di = -1; di <= 1; di++) 
                {
                	
                    for (int dj = -1; dj <= 1; dj++) 
                    {
                    	
                    	//Ignore the middle tile itself.
                        if (di == 0 && dj == 0) continue;
                        
                        //calculates the row and column index of the neighbouring tile.
                        int ni = i + di;
                        int nj = j + dj;
                        
                        //Makes sure that the tile is in bounds of the actual grid.
                        if (ni >= 0 && ni < rows && nj >= 0 && nj < cols) 
                        {
                        	
                        	//If it is a bomb.
                            if (tiles[ni][nj].isMine()) 
                            {
                            	
                            	//Increase the count by one.
                                count++;
                                
                            }
                            
                        }
                        
                    }
                    
                }
                
                //Set the middle tile to equal the amount of tiles around it that are bombs, so the count.
                tiles[i][j].setAdjacentMines(count);
                
            }
            
        }
        
    }
    

    /**
     * Generate mines excluding first clicked tile and neighbors to make every game normal.
     * @param safeRow The tiles row where you initially clicked.
     * @param safeCol The tiles column where you initially clicked.
     */
    private void generateMinesExcluding(int safeRow, int safeCol) 
    {
    	
    	//Counts the number of tiles in the rows, and columns.
        int rows = tiles.length;
        int cols = tiles[0].length;
        
        //Set mineCount to the amount of flags you are limited to.
        int mineCount = flagLimit;

        //Create a boolean 2-D array to keep track of where bombs are, and how many of them.
        boolean[][] mineMap = new boolean[rows][cols];

        //Nested for loops to mark safe tile and neighbors to exclude mines there.
        for (int i = safeRow - 1; i <= safeRow + 1; i++) 
        {
        	
            for (int j = safeCol - 1; j <= safeCol + 1; j++)
            {
            	
            	//If the user clicked (0,0), and we are checking the 8 surrounding tiles, then there are only 3 tiles, 
            	//so we make sure that the tile actually exists.
                if (i >= 0 && i < rows && j >= 0 && j < cols) 
                {
                	
                	//If it does exist, set the tile you clicked and the tiles around it to true, do block bomb 
                	//placement initially.
                    mineMap[i][j] = true;
                    
                }
                
            }
            
        }

        
        //Sets amount of bombs placed to 0.
        int placed = 0;
        
        //While loop to keep looping until either 10 or 40 bombs are placed (varies by difficulty).
        while (placed < mineCount) 
        {
        	
        	//Random number generator between 0-8 (multiplies by 9 but since its it only generates a number between 
        	//0-1 (1 is excluded) then after multiplying by 9 we get 8.99999... since its an int it removes the decimal 
        	//so we get a number between 0-8). It does this for both rows and columns.
            int x = (int) (Math.random() * rows);
            int y = (int) (Math.random() * cols);
            
            //If the tile says false (no bomb).
            if (!mineMap[x][y]) 
            {
            	
            	//Sets that tile to true (places bomb)
                mineMap[x][y] = true;
                
                //Increases the placed variable by 1 to keep the loop.
                placed++;
                
            }
            
        }

        //Nested for loops to go through the array.
        for (int i = 0; i < rows; i++) 
        {
        	
            for (int j = 0; j < cols; j++) 
            {
            	
            	//Sets a varibale of isMine as true or false based o what index i j is in the array.
                boolean isMine = mineMap[i][j];
                
                //If it is a safe tile.
                if (i >= safeRow - 1 && i <= safeRow + 1 && j >= safeCol - 1 && j <= safeCol + 1) 
                {
                	
                	//Force it to be false (no mine)
                    tiles[i][j].setMine(false);
                    
                } 
                
                //If its any other tile.
                else 
                {
                	
                	//Set the actual tiles array to have the value of the boolean array
                    tiles[i][j].setMine(isMine);
                    
                }
                
                //Make sure it isnt revealed or flagged.
                tiles[i][j].resetReveal();
            }
            
        }

        //Calculate all adjacent mines.
        calculateAdjacentMines();

        //Sets minesGenerated to true.
        minesGenerated = true;
    }

    /**
     * Draws everything necessary on the board. Draws the Buttons, aesthetics, flag counter, grid, bombs, 
     * flags, all of it is done here.
     */
    public void draw() 
    {
    	
    	//Goes through the entire 2-D array.
        for (int i = 0; i < tiles.length; i++) 
        {
        	
            for (int j = 0; j < tiles[i].length; j++) 
            {
            	
            	//Draws each individual tile.
                tiles[i][j].draw(gridX, gridY);
                
            }
            
        }
        
        
        //For the MINESWEEPER text and the big bomb for the aesthetics.
        p.fill(0);
        p.ellipse(716,471,176,176);
        p.fill(0);
        p.rect(673,375,86,100);
        p.strokeWeight(5);
        p.line(716, 350, 716, 400);
        p.fill(255, 0, 0);
        p.ellipse(716,350, 20,20);
        p.strokeWeight(0);
        p.fill(255, 255, 255);
        p.ellipse(716,471,150,150);
        p.fill(0);
        p.ellipse(724,471,150,176);
        p.strokeWeight(1);
        p.fill(125);
        p.textAlign(PApplet.CENTER, PApplet.TOP);
        p.textSize(32);
        p.text("MINESWEEPER", buttonX + buttonW / 2, 288);
        
        //Draw the two buttons with their text inside. 
        drawButton(buttonX, buttonY, buttonW, buttonH, buttonText1);
        drawButton(buttonX, buttonY + buttonH + 20, buttonW, buttonH, buttonText2);

        //Draw the flag counter.
        drawFlagCounter();

        //If the game is over.
        if (gameOver) 
        {
        
        	//Draw out the GAME OVER message.
            p.fill(255, 0, 0);
            p.textAlign(PApplet.CENTER, PApplet.TOP);
            p.textSize(24);
            p.text("GAME OVER", 716, 250);
            
        }

        //If the game is won.
        if (gameWon) 
        {
        	
        	//Draw out the YOU WIN message.
            p.fill(0, 150, 0);
            p.textAlign(PApplet.CENTER, PApplet.TOP);
            p.textSize(24);
            p.text("YOU WIN", 716, 250);
            
        }
        
    }

    /**
     * Draws the button and writes the text.
     * 
     * @param x The starting x posiiton of the button.
     * @param y The starting y posiiton of the button.
     * @param w The width of the button.
     * @param h The height of the button.
     * @param text The text written in the button.
     */
    private void drawButton(int x, int y, int w, int h, String text) 
    {
    	
    	//Draws the button and and writes the text on the inside.
        p.fill(180);
        p.rect(x, y, w, h);
        p.fill(0);
        p.textAlign(PApplet.CENTER, PApplet.CENTER);
        p.textSize(16);
        p.text(text, x + w / 2, y + h / 2);
        
    }

    /**
     * Draws the counter for the flags remaining.
     */
    private void drawFlagCounter() 
    {
    	
    	//Draws the flag counter.
        p.fill(0);
        p.textAlign(PApplet.LEFT, PApplet.TOP);
        p.textSize(27);
        
        //Flags left will be equal to the flag limit minus the amount of flags used.
        int flagsLeft = flagLimit - flagsUsed;
        
        //Continue drawing the flag counter.
        p.text(flagsLeft, 721, 212);
        p.line(701, 213 , 701, 231);
        p.fill(255, 0, 0);
        p.rect(701, 213, 16, 9);
        
    }

    /**
     * Handles whenever something is clicked.
     * 
     * @param mx Mouse's x coordinate.
     * @param my Mouse's y coordinate.
     * @param isRightClick Boolean on wheteher it was a right click or a left click.
     */
    public void handleMouseClick(int mx, int my, boolean isRightClick)
    {
    	
        //If the mouse's coordinates are over a button.
        if (mx >= buttonX && mx <= buttonX + buttonW) 
        {
        	
        	//If its over the change difficulty button.
            if (my >= buttonY && my <= buttonY + buttonH) 
            {
            	
            	//Change the difficulty.
                toggleDifficulty();
                
                //Exit.
                return;
                
            }
            
            //If its over the new game button.
            if (my >= buttonY + buttonH + 20 && my <= buttonY + 2 * buttonH + 20) 
            {
            	
            	//Generate the board again.
                generateBoard();
                
                //Exit.
                return;
            
            }
            
        }

        //If the game is over or if the game is won, then dont allow button clicks (except buttons).
        if (gameOver || gameWon) return;

        //For loop to assign a click to a specific tile.
        for (int i = 0; i < tiles.length; i++) 
        {
        	
            for (int j = 0; j < tiles[i].length; j++) 
            {
            	
            	//Set tile equal to the tile that is being checked.
                Tile tile = tiles[i][j];
                
                //If the mouse is clicked inside the tile that is being checked.
                if (tile.isInside(mx, my, gridX, gridY)) 
                {
                	
                	//If it is a right click.
                    if (isRightClick) 
                    {
                    	
                    	//If it is flagged.
                        if (tile.isFlagged()) 
                        {
                        	
                        	//It switches (flagged -> unflagged).
                            tile.toggleFlag();
                            
                            //Flags used becomes less.
                            flagsUsed--;
                            
                        } 
                        
                        //If it isnt flagged.
                        else if (flagsUsed < flagLimit) 
                        {
                        	//Makes the tile flagged.
                            tile.toggleFlag();
                            
                            //Increases the amount of flags used.
                            flagsUsed++;
                        }
                        
                    } 
                    
                    //if it isnt a right click.
                    else 
                    {
                    	//If the tile isnt revealed and isnt flagged.
                        if (!tile.isRevealed() && !tile.isFlagged()) 
                        {
                        	
                            //Generate mines after first click.
                            if (!minesGenerated) 
                            {
                            	//Starts generating the mines.
                                generateMinesExcluding(i, j);
                                
                            }

                            //If the tile is a mine.
                            if (tile.isMine()) 
                            {
                            	
                            	//The game is over, and it reveals all the tiles.
                                gameOver = true;
                                revealAllTiles();
                            
                            } 
                            
                            //If it isnt a bomb.
                            else 
                            {
                            	
                            	//Reveal just that tile.
                                tile.reveal();
                                
                                //If the tile has no adjacent mines.
                                if (tile.adjacentMines == 0) 
                                {
                                	
                                	//Reveal the empty neighbours.
                                    revealEmptyNeighbors(i, j);
                                    
                                }
                                
                                //Check if the user won yet.
                                checkWin();
                            }
                            
                        }
                        
                    }
                    
                    //After finding the right tile, exit.
                    return;
                    
                }
                
            }
            
        }
        
    }
    

    /**
     * Reveal all the tiles.
     */
    private void revealAllTiles() 
    {
    	
    	//For loop that checks all the tiles.
        for (int i = 0; i < tiles.length; i++) 
        {
        	
            for (int j = 0; j < tiles[i].length; j++) 
            {
            	
            	//Reveals them.
                tiles[i][j].reveal();
                
            }
            
        }
        
    }
    

    //Reveal empty neighbors
    private void revealEmptyNeighbors(int row, int col) 
    {
    
    	//Counts the number of tiles in the rows, and columns.
    	int rows = tiles.length;
        int cols = tiles[0].length;

        //For loop that checks all the neighbors of a certain tile.
        for (int di = -1; di <= 1; di++) 
        {
        	
            for (int dj = -1; dj <= 1; dj++) 
            {
            	
            	//The coordinates of the neighboring tile.
                int ni = row + di;
                int nj = col + dj;
                
                //Check if its on the board to not crash the program.
                if (ni >= 0 && ni < rows && nj >= 0 && nj < cols) 
                {
                	
                	//The neighbor tile will equal whats in the 2-D array of that location.
                    Tile neighbor = tiles[ni][nj];
                    
                    //If it isnt revealed, isnt flagged, and isnt a mine.
                    if (!neighbor.isRevealed() && !neighbor.isFlagged() && !neighbor.isMine()) 
                    {
                    	
                    	//Reveal the tile.
                        neighbor.reveal();
                        
                        //If it has no adjacent mines.
                        if (neighbor.adjacentMines == 0) 
                        {
                        	
                        	//Redo this whole thing for the recursive flood reveal thats a popular mechanic in minesweeper.
                            revealEmptyNeighbors(ni, nj);
                            
                        }
                        
                    }
                }
                
            }
          
        }
        
    }
    
    /**
     * Toggle difficulty.
     */
    private void toggleDifficulty() 
    {
    	
    	//If the game difficulty is easy, make it hard.
    	if(GameDifficulty == 1)
    	{
    		GameDifficulty = 2;
    	}
    	
    	//If the game difficulty is hard, make it easy.
    	else if(GameDifficulty == 2)
    	{
    		GameDifficulty = 1;
    	}
    	
    	//Generate the board.
        generateBoard();
        
    }

    /**
     * Check if the user won.
     */
    private void checkWin() 
    {
    	
        //For loop to check every tile.
        for (int i = 0; i < tiles.length; i++) 
        {
        	
            for (int j = 0; j < tiles[i].length; j++) 
            {
            
            	//Set t = to the tile being checked.
            	Tile t = tiles[i][j];
            	
            	//If it isnt a mine and isnt revealed.
                if (!t.isMine() && !t.isRevealed()) 
                {
                	
                	//Theres still a hidden safe tile so that means no win, and exit.
                    return;
                }
                
            }
            
        }
        
        //Set game win equal to true if there are no hidden safe tiles left.
        gameWon = true;
        
    }
    
}  