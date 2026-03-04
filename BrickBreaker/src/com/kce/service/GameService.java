package com.kce.service;

import java.util.HashMap;
import java.util.Map;

import com.kce.entity.Brick;

public class GameService {
    private final int SIZE =7;
    private char[][] grid;
    private Map<String,Brick>bricks;
    private int ballRow;
    private int ballCol;
    private int lives;
    public GameService()
    {
    	grid=new char[SIZE][SIZE];
    	bricks = new HashMap<>();
    	lives = 5;
    	initializeGrid();
    }
    private void initializeGrid()
    {
    	for(int i=0;i<SIZE;i++)
    	{
    		for(int j=0;j<SIZE;j++)
    		{
    			if(i==0 || i==SIZE-1 || j==0 || j==SIZE-1)
    				   grid[i][j]='w';
    			else
    				   grid[i][j]=' ';
    		}
    	}
    	for(int j=1;j<SIZE;j++)
    	{
    		grid[SIZE-2][j]='g';
    	}
    	ballRow=SIZE-2;
    	ballCol=SIZE/2;
    	grid[ballRow][ballCol]='o';
    	addBrick(2,2,1);
    	addBrick(2,3,1);
    	addBrick(2,4,1);
    	addBrick(3,2,1);
    	addBrick(3,3,1);
    	addBrick(3,4,1);
    }
    private void addBrick(int r,int c,int strength)
    {
    	bricks.put(r+","+c,new Brick(r,c,strength));
    	grid[r][c]='1';
    }
    public void displayGrid()
    {
    	for(int i=0;i<SIZE;i++)
    	{
    		for(int j=0;j<SIZE;j++)
    		{
    			System.out.print(grid[i][j]+" ");
    		}
    		System.out.println();
    	}
    	System.out.print("\nBall Lives:"+lives);
    }
    public void moveBall(String direction)
    {
    	if(lives<=0)
    	{
    		System.out.println("Game Over!");
    		return;
    	}
    	int dRow=-1;
    	int dCol=0;
    	switch(direction.toUpperCase())
    	{
    	case "ST":
    		dCol=0;
    		break;
    	case "LT":
    		dCol=-1;
    		break;
    	case "RT":
    		dCol=1;
    		break;
    	default:
    		System.out.println("Invalid Command!");
    		return;
    	}
    	simulateMovement(dRow,dCol);
    }
    private void simulateMovement(int dRow,int dCol)
    {
    	int r=ballRow;
    	int c=ballCol;
    	grid[ballRow][ballCol]='g';
    	while(true)
    	{
    		r+=dRow;
    		c+=dCol;
    		if(grid[r][c]=='w')
    		{
    			if(c==0 || c==SIZE-1)
    				dCol=-dCol;
    			if(r==0)
    				dRow=-dRow;
    			r+=dRow;
        		c+=dCol;
    		}
    		String key=r+","+c;
    		if(bricks.containsKey(key))
    		{
    			Brick brick=bricks.get(key);
    			brick.hit();
    			if(brick.isDestroyed())
    			{
    				bricks.remove(key);
    				grid[r][c]=' ';
    			}
    			lives--;
    			break;
    		}
    		if(grid[r][c]=='g')
    		{
    			break;
    		}
    	}
    	ballRow=SIZE-2;
    	ballCol=SIZE/2;
    	grid[ballRow][ballCol]='o';
    }
}
