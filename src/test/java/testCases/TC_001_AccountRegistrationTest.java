package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass {
	

	
	@Test(groups= {"regression","master"})
	public void verify_account_registration()
	{
		logger.info("**** starting TC_001_AccountRegistrationTest *****");
		
		logger.debug("application logs...");
		
		try
		{
		
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("clicked on MyAccount link");
		
		hp.clickRegister();
		logger.info("clicked on Registration link");
		
		logger.info("Entering customer details");
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNumber());
		
		String password=randomAlphaNumeric();
		
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		logger.info("clicked on continue....");
		
		String confmsg=regpage.getConfirmationMsg();
		
		logger.info("validating expected message....");
		
		
		if(confmsg.equals("Your account has been created!"))
		{
			logger.info("test passed....");
			Assert.assertTrue(true);
		}
		else
		{
			logger.info("test failed....");
			logger.debug("debug logs...");
			Assert.fail();
		}
		
		Assert.assertEquals(confmsg, "Your account has been created!");
		
		}
		
		catch(Exception e)
		{
			logger.error("test failed");
			Assert.fail();
		}
		
		logger.debug("application logs...");
		logger.info("**** finish *****");
		
	}
	
	
	

}
