package Test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class day3 {
	
	@Test(groups={"Smoke"})
	public void WebLogin()
	{
		System.out.println("59");
	}
	@BeforeTest
	public void DM()
	{
		System.out.println("AS");
	}
}
//Q this is my Requirement i have 100 of TC and i have Run only 40 --Filter with Groups 
//