package JavaAccessModifiers;

class B {
	int x = 10;
	public void b1() {
		System.out.println("This is Public method");
	}
	
	protected int z = 200;
	
	protected void protectedMethod() {
		System.out.println("This is a Protected Method");
	}
}

public class Default {

	public static void main(String[] args) {
		B obj = new B(); // Creating instance of class i.e object;
		int output = obj.z;
		System.out.println("Value of z is: " + output);
		obj.b1();
		obj.protectedMethod();
	}

}
