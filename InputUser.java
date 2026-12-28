import java.util.Scanner;
class InputUser{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
System.out.println("Enter 2 numbers:");
int n1 = sc.nextInt();
int n2 = sc.nextInt();
int sum = n1 + n2;
System.out.println("Sum of "+ n1 + "&" + n2 +"=" +sum);
sc.close();
}
}
