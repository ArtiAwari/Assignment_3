class Employee{
int Salary=100000;
public void Display(){
System.out.println("In Employee class!");
}
}

public class Programmer extends Employee
{
int Bonus=10000;
public void Show()
{
System.out.println("In Programmer class!");
}
public static void main(String args[]){
Programmer p=new Programmer();
p.Display();
p.Show();
int total=p.Salary+p.Bonus;
System.out.println("Total Amount:"+total);
}
}