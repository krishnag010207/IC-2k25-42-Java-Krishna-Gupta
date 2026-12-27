class Student{
int rollNo;
String name;
float marks1;
float marks2;
float marks3;
Student (int r, String n, float m1, float m2, float m3)//constructor 
{
rollNo = r;
name = n;
marks1 = m1;
marks2 = m2;
marks3 = m3;
}
void display()//method to dispaly student details 
{
float sum = marks1 + marks2 + marks3;
float percentage = (sum / 300.0f) * 100;
System.out.println("Roll Number: "+ rollNo);
System.out.println("Name: " + name);
System.out.println("Total marks:" + sum);
System.out.println("Percentage:" + percentage + "%");
}
public static void main(String args[])
{
Student S1 = new Student(1,"sam",80,85,90);
Student S2 = new Student(2,"felix",90,92,82);
Student S3 = new Student(3,"han",80,85,90);
S1.display();
S2.display();
S3.display();
}
}
