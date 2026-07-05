public class SwapTwoNumbers{
    public static void main(String[] args){
        
        int m = 9, n = 5;
        System.out.println("Before swapping: m = " + m + ", n = " + n);

        int temp = m;
        m = n;
        n = temp;

        System.out.println("After swapping: m = " + m + ", n = " + n);
    }
}


/* A temporary memory cell is created to hold one value during the swap.
The value in the temporary variable is assigned to the other variable after swapping.
The temporary variable acts as a helper and does not appear in the final output.*/