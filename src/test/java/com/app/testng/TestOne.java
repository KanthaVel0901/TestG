package com.app.testng;

import org.testng.annotations.Test;

public class TestOne {

	@Test(invocationCount = 100)
	public void pass()
	{
		System.out.println("pass");
	}
}
