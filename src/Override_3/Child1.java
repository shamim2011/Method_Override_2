package Override_3;

public class Child1 extends Parent {
	@Override
	public float display() {   //ERROR bcz return type is changed
		System.out.println("Inside the child1 class");
		return 5.5f;
	}
}
