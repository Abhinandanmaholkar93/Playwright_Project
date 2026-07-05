package com.qa.opencart.tests;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;
import org.testng.Assert;
import org.testng.annotations.Test;


public class LoginPageTest extends BaseTest
{
   @Test (priority = 1)
    public void loginPageNavigationTest()
   {
       loginPage=homePage.navigateToLoginPage();
       String actTitle=loginPage.getLoginPageTitle();
       System.out.println(actTitle);
       Assert.assertEquals(actTitle, AppConstants.LOGIN_PAGE_TITLE);
   }

   @Test (priority = 2)
    public void forgotPasswordLinkExistTest()
   {
       Assert.assertTrue(loginPage.isForgotPwdLinkExist());
   }

   @Test(priority = 3)
    public void loginTest()
   {
       Assert.assertTrue(loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim()));
   }
}
