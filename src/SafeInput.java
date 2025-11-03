import java.util.Scanner;
public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt)

    {

        String retString = ""; // Set this to zero length. Loop runs until it isn't

        do

        {

            System.out.print("\n" +prompt + ": "); // show prompt add space

            retString = pipe.nextLine();

        }while(retString.length() == 0);



        return retString;



    }

    public static int getInt(Scanner pipe, String prompt) {

        int retInt = 0;

        boolean loop = true;

        do {

            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextInt()) {

                retInt = pipe.nextInt();

                pipe.nextLine();

                loop = false;

            }
            else {

                System.out.println("Error: Invalid Input Received...");

                pipe.nextLine();

                loop = true;
            }

        } while (loop == true);

        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt) {

        double retDouble = 0;

        boolean loop = true;

        do {

            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextDouble()) {

                retDouble = pipe.nextDouble();

                pipe.nextLine();

                loop = false;

            }
            else {

                System.out.println("Error: Invalid Input Received...");

                pipe.nextLine();

                loop = true;
            }

        } while (loop == true);

        return retDouble;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {

        int testRangedInt = 0;

        boolean loop = true;

        do {

            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextInt()) {

                testRangedInt = pipe.nextInt();

                pipe.nextLine();

                if (testRangedInt >= low && testRangedInt <= high) {

                    loop = false;

                }
                else {

                    System.out.println("Error: Input Must Fall Within Range...");

                    loop = true;

                }
            }
            else {

                System.out.println("Error: Invalid Input Received...");

                pipe.nextLine();

                loop = true;

            }

        } while (loop == true);

        return testRangedInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {

        double testRangedDouble = 0;

        boolean loop = true;

        do {

            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextDouble()) {

                testRangedDouble = pipe.nextDouble();

                pipe.nextLine();

                if (testRangedDouble >= low && testRangedDouble <= high) {

                    loop = false;

                }
                else {

                    System.out.println("Error: Input Must Fall Within Range...");

                    loop = true;

                }
            }
            else {

                System.out.println("Error: Invalid Input Received...");

                pipe.nextLine();

                loop = true;

            }

        } while (loop == true);

        return testRangedDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt) {

        boolean retBoolean = false;

        String pipeInput;

        boolean loop = true;

        do {

            System.out.print("\n" + prompt + ": ");

            pipeInput = pipe.nextLine();

            if (pipeInput.equalsIgnoreCase("Y")) {

                retBoolean = true;

                loop = false;

            }
            else if (pipeInput.equalsIgnoreCase("N")) {

                retBoolean = false;

                loop = false;

            }
            else{

                System.out.println("Error: Invalid Input Received...");

                loop = true;

            }

        } while (loop == true);

        return retBoolean;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx) {

        String retRegEx;

        boolean loop = true;

        do {

            System.out.print("\n" + prompt + ": ");

            retRegEx = pipe.nextLine();

            if (retRegEx.matches(regEx)) {

                loop = false;

            }
            else{

                System.out.println("Error: Invalid Input Received...");

                loop = true;

            }

        } while (loop == true);

        return retRegEx;
    }

    public static void prettyHeader(String msg) {

        int offset = 0;

        for (int asteriskCounter = 1; asteriskCounter <= 60; asteriskCounter++){

            System.out.print("*");

        }
        System.out.println();

        if (msg.length() > 54) {

            msg = "Error: Msg Too Long";

        }

        offset = ((60 - msg.length()) / 2) + 1; //the +1 accounts for where the extra space should be before starting msg

        for (int asteriskCounter = 1; asteriskCounter <= 60; asteriskCounter++){

            if (asteriskCounter <= 3 || asteriskCounter >= 58) {

                System.out.print("*");

            }
            else if (asteriskCounter == offset) {

                System.out.print(msg);

                asteriskCounter += (msg.length() - 1); //ensures that this iteration of for isn't counter with addition

            }
            else {

                System.out.print(" ");

            }

        }
        System.out.println();

        for (int asteriskCounter = 1; asteriskCounter <= 60; asteriskCounter++){

            System.out.print("*");

        }

    }

}
