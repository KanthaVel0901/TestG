package com.app.testng;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Parameter_Test {
	

	@Parameters({"username"})
	@Test
	public void test2( String user) {
		
		System.out.println(user);
		
	}
	
	@Parameters({"password"})
	@Test
	public void test3(String pass) {
		
		System.out.println(pass);
	}

}
