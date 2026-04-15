package com.pluralsight;

public class Main
{
    public static void loop(Dice dice) {
        int dice1;
        int dice2;
        int sumDice;

        for (int i = 0; i < 100; i++) {
            dice1 = dice.roll();
            dice2 = dice.roll();

            sumDice = dice1 + dice2;

            System.out.println("Roll " + (i + 1) + ": " + dice1 + " - "
                    + dice2 + " Sum: " + sumDice);

            if (sumDice == 2) {
                dice.addTwoCounter();
            } else if (sumDice == 4) {
                dice.addFourCounter();
            } else if (sumDice == 6) {
                dice.addSixCounter();
            } else if (sumDice == 7) {
                dice.addSevenCounter();
            }
        }
    }

    public static void displayCounter(Dice dice)
    {
        System.out.println("Number of 2's: " + dice.getTwoCounter()
                + "\nNumber of 4's: " + dice.getFourCounter()
                + "\nNumber of 6's: " + dice.getSixCounter()
                + "\nNumber of 7's: " + dice.getSevenCounter());
    }

    static void main()
    {
        Dice dice = new Dice();
        loop(dice);
        displayCounter(dice);
    }

}
