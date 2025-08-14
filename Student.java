import java.util.Scanner;
class College{
int Phy;
int Math;
int IT;
College(int P,int M,int I){
Phy=P;
Math=M;
IT=I;
}
}

public class Student extends College{
int Chem;
int Bio;
public Student(int P,int M,int I,int C,int B){
super(P,M,I);
Chem=C;
Bio=B;
}
public static void main(String args[]){
Scanner s=new Scanner(System.in);
System.out.println("Enter Physics Marks:");
int P=s.nextInt();
System.out.println("Enter Maths Marks:");
int M=s.nextInt();
System.out.println("Enter IT Marks:");
int I=s.nextInt();
System.out.println("Enter Chem Marks:");
int C=s.nextInt();
System.out.println("Enter Bio Marks:");
int B=s.nextInt();
Student st=new Student(P,M,I,C,B);
int total=st.Phy+st.Math+st.IT+st.Chem+st.Bio;
int ave=total/5;
System.out.println("Average:"+ave);
}
}