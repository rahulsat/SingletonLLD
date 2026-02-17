package singletonExample;


//Eager Intilization
/*class Singleton{
	private static Singleton instance;
	private Singleton() {
		//private constructor wont allow you to create a new instance
		System.out.println("Single instance is created");
	}
	public static Singleton createInstance() {
		instance= new Singleton();
	
		return instance;
	}
}*/
//Lazy intilizaton
class Singleton{
	private static Singleton instance;
	private Singleton() {
		//private constructor wont allow you to create a new instance
		System.out.println("Single instance is created");
	}
	public static Singleton createInstance() {
		if(instance==null) {
			instance= new Singleton();
		}
	
		return instance;
	}
}

public class demo {
	public static void main(String args[]) {
		Singleton s1=Singleton.createInstance();
		System.out.println(s1);
		Singleton s2=Singleton.createInstance();
		System.out.println(s2);
	}
}
