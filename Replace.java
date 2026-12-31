import java.util.Scanner;

class Replace
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String str = sc.nextLine();

        System.out.println("Enter the text to replace:");
        String oldText = sc.nextLine();

        System.out.println("Enter the new text:");
        String newText = sc.nextLine();

        String result = str.replace(oldText, newText);

        System.out.println("Original String: " + str);
        System.out.println("Replaced String: " + result);

        sc.close();
    }
}
