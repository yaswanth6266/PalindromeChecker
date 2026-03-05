import java.util.*;

public class UC6_QueueStackPalindrome {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        for(char c : str.toCharArray())
        {
            stack.push(c);
            queue.add(c);
        }

        boolean palindrome = true;

        while(!stack.isEmpty())
        {
            if(stack.pop() != queue.remove())
            {
                palindrome = false;
                break;
            }
        }

        if(palindrome)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}