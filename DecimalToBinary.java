/* Java Program for Decimal to Binary Conversion

Binary-to-decimal conversion is done to convert a number given in the binary system to its equivalent in the decimal number system. A number system is a format to represent numbers in a certain way. 

Binary Number System - The binary number system is used in computers and electronic systems to represent data, and it consists of only two digits, which are 0 and 1. 
Decimal Number System - The decimal number system is the most commonly used number system worldwide, which is easily understandable to people. It consists of digits from 0 to 9.

Examples: 

Given a decimal number as input, we need to write a program to convert the given decimal number into an equivalent binary number.

Input: 7
Output: 111

Input: 33
Output: 100001 */



import java.io.*;

class DecimalToBinary 
{
    // function to convert decimal to binary
    static void decToBinary(int n)
    {
        // array to store binary number
        int[] binaryNum = new int[1000];
 
        // counter for binary array
        int i = 0;
        while (n > 0) 
        {
            // storing remainder in binary array
            binaryNum[i] = n % 2;
            n = n / 2;
            i++;
        }
 
        // printing binary array in reverse order
        for (int j = i - 1; j >= 0; j--)
            System.out.print(binaryNum[j]);
    }
    
    // driver program
    public static void main (String[] args) 
    {
        int n = 138;
          System.out.println("Decimal - " + n);
        System.out.print("Binary - ");
          decToBinary(n);
    }
}