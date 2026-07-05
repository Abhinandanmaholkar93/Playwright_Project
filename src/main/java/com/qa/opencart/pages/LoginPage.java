package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage
{
    private Page page;

    private String userName="//input[@id='input-email']";
    private String password="//input[@id='input-password']";
    private String loginButton="input[value='Login']";
    private String forgotPasswordLink="div[class='form-group'] a";
    private String logoutLink="//a[@class='list-group-item'][normalize-space()='Logout']";


    public  LoginPage(Page page)
    {
        this.page=page;
    }

    public String getLoginPageTitle()
    {
        return page.title();
    }

    public boolean isForgotPwdLinkExist()
    {
        return page.isVisible(forgotPasswordLink);
    }

    public boolean doLogin(String emailId, String pass)
    {
        System.out.println("Username is "+emailId+" Password is "+pass);
       page.fill(userName,emailId);
       page.fill(password,pass);
       page.click(loginButton);
       if (page.isVisible(logoutLink))
       {
           System.out.println("Successfully logged in");
           return true;
       }
       return false;
    }
}
