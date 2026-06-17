package com.loginTest;

import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.pageObject.LoginPom;
import com.utility.BaseClass;

public class VerifyTest001 extends BaseClass {

	@Test
	public void verifyLoginTest() {
		LoginPom login= PageFactory.initElements(driver,LoginPom.class  );
		login.getUsername().sendKeys("standard_user");
		login.getPassword().sendKeys("secret_sauce");
		login.getLoginButton().click();
//		driver.findElement(By.xpath("(//input[@class='input_error form_input'])[1]")).sendKeys("standard_user");
//		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("secret_sauce");
//		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		
	}
	
}
