public class Inheritance
{
    public static void amin(String[] args)
    {
        System.out.println("hello");
        Display obj=new Display();
        obj.setName("Raj Singh",23);
        obj.display();

    }
}
class Student
{
    String name;
    int age;
    void setName(String name,int age)
    {
        this.name=name;
        this.age=age;
    }

}
class Display extends Student
{
    void display()
    {
        System.out.println("My Name is: "+name+" Age"+age);
    }

}