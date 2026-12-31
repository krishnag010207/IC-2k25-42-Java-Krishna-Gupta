import java.util.Scanner;
class SubString
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
System.out.println("Enter a string:");
String str = sc.nextLine();
System.out.println("Enter starting index:");
int start = sc.nextInt();
System.out.println("Enter ending index:");
int end  = sc.nextInt();
String result = str.substring(start,end);
System.out.println("orignal string:"+str);
System.out.println("extracted substring:"+result);
sc.close();
}
}
