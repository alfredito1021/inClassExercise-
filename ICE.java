import java.util.Scanner;
public class ICE {
    public static void main(String[]args){
        Scanner keyboard = new Scanner(System.in);
        // Part 1 //
       // Question #1 //
       // It's clearer for me because the procedure goes step by step in the same line //


       // Part 2 //
       // 10, 7, 4, 1 //
     for (int i = 10; i >= 1; i-=3) 
        {
        System.out.println(i);
        }
        // 20, 15, 10, 5 //
        for (int i = 20; i >= 5; i-=5) 
        {
        System.out.println(i);
        }

        // Part 3 //
        // BUG: A //
        WRONG:
        for (int i = 1; i <= 5; i++);
    {
    System.out.println("Hello");
    }


        FIXED:
          for (int i = 1; i <= 5; i++);
     {
        for (int col = 1; col <= 5; col++) 
        {
             System.out.println("Hello");
       
        }
      
    }
        WRONG: 
        for (int i = 1; i <= 5; i++);
        {
        System.out.println("Hello");
        }
        FIXED: 
           for (int i = 1; i <= 5; i++)
        {
        System.out.println("Hello");
        }  //  The ; doesn't have to be there //

        // BUG: B //
        
        WRONG:
        
        for (int row = 1; row < 4; row++) {
    for (int col = 1; col <= row; col++) {
        System.out.print("*");
        }
    System.out.println();
        }
        FIXED:
        
        int n = 1;
    for (int row = 4; row >= n; row--) 
    {
        for (int col = 1; col <= row; col++) 
        {
        System.out.print("*");
        }
    System.out.println();
    }
        

        // Part 4 //

        // Task A: //
        int n = 5;
        for (int row = 1; row <= n; row++) 
        {
                for (int col = 1; col <= 3; col++ ) 
                {
                System.out.print("*");
                }
        System.out.println();
        }

        // Task B: //
        int n = 4;
        for (int row = 1; row <= n; row++) {
    for (int col = 1; col >= row ; col++) {
        System.out.print("*");
    }
    System.out.println();
    }

        // Task C: //

        int n = 1;
    for (int row = 4; row >= n; row--) {
    for (int col = 1; col <= row; col++) {
        System.out.print("*");
    }
    System.out.println();
    }
    }

}
