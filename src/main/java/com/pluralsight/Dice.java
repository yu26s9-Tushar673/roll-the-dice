package com.pluralsight;

public class Dice
{
    private int twoCounter;
    private int fourCounter;
    private int sixCounter;
    private int sevenCounter;

    public Dice()
    {
        this.twoCounter = 0;
        this.fourCounter = 0;
        this.sixCounter = 0;
        this.sevenCounter = 0;
    }

    // Roll function
    public int roll()
    {
        int randNum = (int)(Math.random() * 6) + 1;
        return randNum;
    }

    // Getters and Setters
    public int getTwoCounter()
    {   return twoCounter;  }

    public void addTwoCounter()
    {   this.twoCounter += 1;   }

    public int getFourCounter()
    {   return fourCounter; }

    public void addFourCounter()
    {   this.fourCounter += 1; }

    public int getSixCounter()
    {   return sixCounter;  }

    public void addSixCounter()
    {   this.sixCounter += 1;   }

    public int getSevenCounter()
    {   return sevenCounter;    }

    public void addSevenCounter()
    {   this.sevenCounter += 1;   }
}
