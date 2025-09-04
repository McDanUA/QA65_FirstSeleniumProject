package com.ait.qa65;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FirstSeleniumTest {
    WebDriver driver;

    //before method - setUP
    @BeforeMethod

    public void setUP(){
        driver = new ChromeDriver();
//        driver.get("https://www.google.com");//without history


        //maximize browser to window
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com");
        //wait for all elements on the site
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        driver.navigate().to("https://www.amazone.com");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
//        driver.navigate().to("https://www.google.com");

    }
    //test -
//    @Test
//    public void openGoogleTest(){
//        System.out.println("Google!!!");
//    }
    @Test
    public void openGoogleTest(){
        System.out.println("Goole!!!");
    }
    //after - tearDown
    @AfterMethod (enabled = true)
    public void tearDown(){
//        driver.quit();//all tabs and browser
        driver.close();//only one tab(if fan only one -> close browser)

    }

}
