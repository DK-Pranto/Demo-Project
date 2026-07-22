package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_003_LoginDDT extends BaseClass

{

	@Test(dataProvider="LoginData",dataProviderClass=DataProviders.class)
	
	public void verify_loginDDT(String email, String password, String exp)
	
	{
		logger.info("** Starting tc 003***");
		
		try {
		
		//homepage
				HomePage hp=new HomePage(driver);
				hp.clickMyAccount();
				logger.info("clicked on myaccount link on the hope page..");
				hp.clickLogin();
				logger.info("clicked on login link under myaccount..");
				
				//Login page
				AccountRegistrationPage lp=new AccountRegistrationPage(driver);
				logger.info("Entering valid email and password");
				lp.setEmail(p.getProperty("email"));
				lp.setPassword(p.getProperty("pasword"));
				//lp.clickLogin();
				logger.info("clicked on login button");
				
				//MyAccountPage
				MyAccountPage mac=new MyAccountPage(driver);

				
				boolean targetPage=mac.isMyAccountPageExists();
				
				if(exp.equalsIgnoreCase("Valid"))
				{
					if(targetPage==true)
					{
						mac.clickLogout();
						Assert.assertTrue(true);
						
					}
					else
					{
						Assert.assertTrue(false);
						
					}
					
				}
				
				if(exp.equalsIgnoreCase("Invalid"))
				{
					if(targetPage==true)
					{
						mac.clickLogout();
						Assert.assertTrue(false);
						
					}
					else
					{
						Assert.assertTrue(true);
					}
					
				}
		}
				
				catch(Exception e)
				{
					Assert.fail();
				}
		
		
		logger.info ("****Finish TC 003*****");	
	}
	
	
}
