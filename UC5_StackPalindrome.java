import java.util.Scanner;
import java.util.Stack;

public class UC5_StackPalindrome {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Character> stack = new Stack<>();

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        for(char c : str.toCharArray())
        {
            stack.push(c);
        }

        String rev = "";

        while(!stack.isEmpty())
        {
            rev = rev + stack.pop();
        }

        if(str.equals(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}