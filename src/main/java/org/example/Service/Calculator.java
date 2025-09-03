package org.example.Service;

public class Calculator {
    public static int addTwo(int a, int b)
    {
        return a+b;
    }

    public static int productTwo(int a, int b)
    {
        return a*b;
    }

    public static int addAny(int...n)
    {
        int sum = 0;
        for (int x : n) {
            sum += x;
        }
        return sum;

    }

}
