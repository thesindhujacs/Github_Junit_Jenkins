package com.bnmit;

public class Greatest {

    public static int findGreatest(int num1, int num2, int num3) {

        if (num1 >= num2 && num1 >= num3)
            return num1;

        else if (num2 >= num1 && num2 >= num3)
            return num2;

        else
            return num3;
    }

    public static void main(String[] args) {

        int num1 = 10, num2 = 20, num3 = 30;

        int greatest = findGreatest(num1, num2, num3);
        System.out.println(greatest + " is the greatest");
    }
}