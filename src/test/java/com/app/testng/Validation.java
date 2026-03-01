package com.app.testng;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Validation {
	
	@Test
	public void test1() {
	String s = "Welcome";
	Assert.assertEquals("welcome",s );	
	System.out.println("next line");
	}
	
	@Test
	public void test2() {
		String s = "Welcome";
		SoftAssert s1 = new SoftAssert();
		s1.assertAll();
		s1.assertEquals("welcome",s);
		System.out.println("next line");
	}
	
	@Test
	public void test3() {
		
	}



}
