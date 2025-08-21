package Override_4;

public class Child1 extends Parent {
	@Override
	public Electronics display() {   //ERROR bcz return type is changed
		System.out.println("Inside the child1 class");
		return new Electronics();
	}
}
