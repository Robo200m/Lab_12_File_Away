import java.util.Scanner;

public class SafeInput {
    private static Scanner in = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String retVal = "";
        do {
            System.out.print(prompt + ": ");
            retVal = in.nextLine().trim();
        } while (retVal.length() == 0);
        return retVal;
    }

    public static int getInt(String prompt) {
        int retVal = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            if (in.hasNextInt()) {
                retVal = in.nextInt();
                valid = true;
            } else {
                in.nextLine();
            }
            in.nextLine();
        } while (!valid);
        return retVal;
    }

    public static int getRangedInt(String prompt, int low, int high) {
        int retVal = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (in.hasNextInt()) {
                retVal = in.nextInt();
                if (retVal >= low && retVal <= high) {
                    valid = true;
                }
            } else {
                in.nextLine();
            }
            in.nextLine();
        } while (!valid);
        return retVal;
    }

    public static double getDouble(String prompt) {
        double retVal = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            if (in.hasNextDouble()) {
                retVal = in.nextDouble();
                valid = true;
            } else {
                in.nextLine();
            }
            in.nextLine();
        } while (!valid);
        return retVal;
    }

    public static double getRangedDouble(String prompt, double low, double high) {
        double retVal = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (in.hasNextDouble()) {
                retVal = in.nextDouble();
                if (retVal >= low && retVal <= high) {
                    valid = true;
                }
            } else {
                in.nextLine();
            }
            in.nextLine();
        } while (!valid);
        return retVal;
    }

    public static boolean getYNConfirm(String prompt) {
        String response = "";
        do {
            System.out.print(prompt + " [Y/N]: ");
            response = in.nextLine().trim().toUpperCase();
        } while (!response.equals("Y") && !response.equals("N"));
        return response.equals("Y");
    }

    public static String getRegExString(String prompt, String regEx) {
        String response = "";
        boolean valid = false;
        do {
            System.out.print(prompt + ": ");
            response = in.nextLine().trim();
            if (response.matches(regEx)) {
                valid = true;
            }
        } while (!valid);
        return response;
    }
}