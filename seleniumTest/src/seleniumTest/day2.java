package seleniumTest;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day2 {

//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}
@Test
public void Demo2() {
	System.out.println("hello demoday2");
}

@BeforeTest
public void prerequiste() {
	System.out.println("beforeTest");
}


}
