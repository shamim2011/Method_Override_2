package Override_4;

public class Child2 extends Parent {
	@Override
	public Laptop display() {   // Different return type is allow bcz of CO-VARIENT return type
		System.out.println("Inside the child2 class");
		return new Laptop();
	}
}
