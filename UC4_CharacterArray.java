import java.util.Scanner;

public class UC4_CharacterArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        char[] arr = str.toCharArray();
        boolean palindrome = true;

        for(int i = 0; i < arr.length/2; i++)
        {
            if(arr[i] != arr[arr.length-1-i])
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