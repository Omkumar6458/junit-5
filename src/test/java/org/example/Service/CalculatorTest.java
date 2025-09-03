package org.example.Service;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @BeforeEach
    public void setup()
    {
        System.out.println("SET UP GET COMPLETE ");
    }

    @AfterEach
    public void setin()
    {
        System.out.println("SET IN  GET COMPLETED ");
        System.out.println(  );
    }



    @BeforeAll
    public static void init()
    {
        System.out.println("Before every thing ");
    }
    @Test
   // @DisplayName("this is custom naame ")
    public void addTwonumberTest()
    {
        System.out.println("FIRST TEST CASE");
        int result = Calculator.addTwo(8,0);

        int exp = 8;

        Assertions.assertEquals(exp,result);

    }

    @Test
    public void productTwoTest()
    {
        System.out.println("SECOND TEST CASE");
        int res = Calculator.productTwo(9,2);
        int exp = 18;
        Assertions.assertEquals(exp,res);

    }

    @Test
    public void sumAnyTest()
    {
        System.out.println("THIRD  TEST CASE");
        int res = Calculator.addAny(9,8,7,6);
        int exp = 30;
        Assertions.assertEquals(exp,res);

    }

    @AfterAll
    public static void cleanUp()
    {
        System.out.println("Clean up ");
    }

}
