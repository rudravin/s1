package slip;

import java.util.Scanner;

class staff{
	protected int id;
	protected String name;
	  staff( int id, String name){
		  this.id=id;
		  this.name=name;
	  }
}
class officestaff extends staff{
	String dept;
	officestaff(int id,String name,String dept){
		super(id,name);
		this.dept=dept;
	}
	void display() {
		System.out.println(""+id+""+name+""+dept);
	}
}
public class s12 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n;
		System.out.println("enter the how many record ");
		n=sc.nextInt();
		officestaff s[]=new officestaff[n];
		System.out.println("enter the id name dept");
		for(int i=0;i<n;i++) {
			int id=sc.nextInt();
			String name=sc.next();
			String dept=sc.next();
			s[i]=new officestaff(id,name,dept);
		}
		for(int i=0;i<n;i++) {
			s[i].display();
		}
	}
}


