package TestConditions;

public class ScoreCheck {

    static void main() {


        int Score = 95;

        if (Score >= 85) {
            System.out.println("Excellent");
        }

        else if (Score >= 75 && Score < 90 ) {
            System.out.println("Good");

        }
        else System.out.println("Failed");


    }


}

