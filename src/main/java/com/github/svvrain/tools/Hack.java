package com.github.svvrain.tools;

import java.util.Scanner;

public class Hack {
    Scanner s;

    public Hack(Scanner s) {
        this.s = s;
    }

    public static int inputInt(Scanner s, int min, int max, String message) {
        while (true) {
            System.out.println(message);
            String str = s.nextLine();
            try {
                int res = Integer.parseInt(str);
                if (res >= min && res <= max) {
                    return res;
                } else {
                    System.out.println("There is not this item in the menu, " + message);

                }
            } catch (NumberFormatException e) {
                System.out.println("Warning: Input a number from " + min + " to " + max);
            }
        }
    }

    public static String inputString(Scanner s, String message) {
        System.out.println(message);
        String name = s.nextLine();
        return name;
    }

    public static double inputDouble(Scanner s, String message) {
        while (true) {
            System.out.println(message);
            String str = s.nextLine();
            try {
                double value = Double.parseDouble(str);
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Warning: Input a double number");
            }
        }
    }


}

