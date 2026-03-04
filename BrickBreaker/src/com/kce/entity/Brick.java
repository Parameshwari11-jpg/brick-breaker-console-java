package com.kce.entity;

public class Brick {
    private int row;
    private int col;
    private int strength;
	public Brick(int row, int col, int strength) {
		super();
		this.row = row;
		this.col = col;
		this.strength = strength;
	}
	public int getRow() {
		return row;
	}
	public void setRow(int row) {
		this.row = row;
	}
	public int getCol() {
		return col;
	}
	public void setCol(int col) {
		this.col = col;
	}
	public int getStrength() {
		return strength;
	}
	public void setStrength(int strength) {
		this.strength = strength;
	}
    public void hit()
    {
    	strength--;
    }
    public boolean isDestroyed()
    {
    	return strength<=0;
    }
}
