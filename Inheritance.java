class Animal//parent class
{ 
    void eat()//method1
    {
        System.out.println("Animal is eating.");
    }
}
class Dog extends Animal//child class
{
    void bark()//method2
    {
        System.out.println("Dog is barking.");
    }
}
class Inheritance
{
    public static void main(String args[])
    {
        Dog d = new Dog();//dog object

        d.eat();//calling both methods
        d.bark();
    }
}
