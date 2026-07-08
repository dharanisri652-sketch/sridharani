class Studentt {
    String name;
    String dept;
    int age;
    int roll_no;
    void display(){
        System.out.println(name);
        System.out.println(dept);
        System.out.println(age);
        System.out.println(roll_no);
    }
}
class Student{
    public static void main(String[]args)
    {
    Studentt s1=new Studentt();
    s1.name="Sri";
    s1.dept="IT";
    s1.age=20;
    s1.roll_no=2;
    s1.display();
    }
}
