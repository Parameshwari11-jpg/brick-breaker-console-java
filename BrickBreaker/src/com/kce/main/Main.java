package com.kce.main;

import java.util.Scanner;

import com.kce.service.GameService;

public class Main {
    public static void main(String[] args)
    {
    	Scanner sc=new Scanner(System.in);
    	GameService game = new GameService();
    	System.out.println("====================================");
    	System.out.println("      WELCOME TO BRICK BREAKER      ");
    	System.out.println("====================================");
    	System.out.println("Grid Size : 7 X 7");
    	System.out.println("Ball Lives : 5");
    	System.out.println("Commands:");
    	System.out.println("  St  -> Straight Up");
    	System.out.println("  Lt  -> Left Diagonal");
    	System.out.println("  Rt  -> Right Diagonal");
    	System.out.println("====================================");
    	while(true)
    	{
    		System.out.println("\n1.Display Grid");
    		System.out.println("\n2.Move Ball(St/Lt/Rt)");
    		System.out.println("\n3.Exit");
    		System.out.println("\nEnter choice:");
    		int choice = sc.nextInt();
    		switch(choice)
    		{
    		case 1:
    			game.displayGrid();
    			break;
    		case 2:
    			System.out.print("Enter Direction(St/Lt/Rt):");
    			String dir=sc.next();
    			game.moveBall(dir);
    			break;
    		case 3:
    			System.out.println("Thank you for playing Brick Breaker!");
    			System.out.println("Exiting Game...");
    			return;
    		default:
    			System.out.println("Invalid choice! Try again.");
    		}
    	}
    }
}
