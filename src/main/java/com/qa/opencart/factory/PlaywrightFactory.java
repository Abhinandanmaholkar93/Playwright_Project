package com.qa.opencart.factory;

import com.microsoft.playwright.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PlaywrightFactory
{
    Playwright playwright;
    Browser browser;
    BrowserContext browserContext;
    Page page;
    Properties prop;



    public Page initBrowser(Properties prop)
    {
        String browserName=prop.getProperty("browser").trim();
        playwright=Playwright.create();


        switch (browserName.toLowerCase())
        {
            case "chromium":
                browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "firefox":
                browser=playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "safari":
                browser=playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false));
                break;
            case "chrome":
                browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
                break;
            default:
                System.out.println("Please pass the right browser name: ");
                break;
        }
        browserContext=browser.newContext();
        page= browserContext.newPage();
        page.navigate(prop.getProperty("url").trim());
        return page;
    }

    // Initialize properties from config file

    public Properties initPro()  {
        try {
            FileInputStream ip=new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//config//config.properties");
            prop=new Properties();
            try {
                prop.load(ip);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
 return prop;
    }

}
