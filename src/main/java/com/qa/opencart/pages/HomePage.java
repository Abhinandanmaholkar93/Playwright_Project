package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage
{
    private Page page;

    private String search="div#search input";
    private String searchIcon="div#search button";
    private String searchPageHeader="div#content h1";
    private String loginLink="a:text('Login')";
    private  String myAccountLink="a[title='My Account']";

    public  HomePage(Page page)
    {
        this.page=page;
    }
// To get the title of the page
    public String getHomePageTitle()
    {
        String actTitle= page.title();
        System.out.println("Title of the page is: "+actTitle);
        return actTitle;
    }
//To get the URL of the page
    public  String getHomePageURL()
    {
        String actualURL= page.url();
        System.out.println("URL of the page is: "+actualURL);
        return  actualURL;
    }
//get the search product
    public String doSearch(String productName)
    {
        page.fill(search,productName);
        page.click(searchIcon);
        String actualSearchHeader= page.textContent(searchPageHeader);
        System.out.println("Search header title is: "+actualSearchHeader);
        return actualSearchHeader;
    }

    public LoginPage navigateToLoginPage()
    {
        page.click(myAccountLink);
        page.click(loginLink);
        return new LoginPage(page);
    }

}
