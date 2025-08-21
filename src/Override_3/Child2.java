package Override_3;

public class Child2 extends Parent {
	@Override
	public int display() {   // NO ERROR return type is same
		System.out.println("Inside the child2 class");
		return 4;
	}
}
