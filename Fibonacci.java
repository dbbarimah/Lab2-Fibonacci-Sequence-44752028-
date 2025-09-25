import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        System.out.println("Fibonacci Sequence Generator");
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of terms: "); 
        int num = input.nextInt();
  
        int first_num = 0;
        int second_num = 1;

        for (int i = 1; i <= num; i++) {
            int next_num = a + b;
            first_num = second_num;
            second_num = next_num;
            System.out.print(first_num + " ");
        }
    }
}
