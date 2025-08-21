package Override_2_3;


class Parent {
	void display() {   // default access specifier
		System.out.println("Inside the parent class");
	}
}

class Child1 extends Parent {
	@Override
	public void display() {   // or protected or default
		System.out.println("Inside the child1 class");
	}
}

class Child2 extends Parent {
	@Override
	protected void display() {     // or public  or default
		System.out.println("Inside the child2 class");
	}
}
public class ParentApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child1 ch1=new Child1();ch1.display();
		Child2 ch2=new Child2();ch2.display();
	}
}
