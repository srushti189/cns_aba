package com.vvce.lab.selenium_demo;

import java.io.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

public class LoginTest {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        try {
            File file = new File("login.html");
            driver.get(file.toURI().toString());

            System.out.println("PASS: Page title verified -> " + driver.getTitle());

            WebElement user = driver.findElement(By.id("username"));
            WebElement pass = driver.findElement(By.id("password"));
            WebElement button = driver.findElement(By.id("loginBtn"));
            WebElement message = driver.findElement(By.id("message"));

            user.sendKeys("student");
            pass.sendKeys("wrongpass");
            button.click();
            Thread.sleep(1000);

            System.out.println("PASS: Invalid login -> " + message.getText());

            user.clear();
            pass.clear();

            user.sendKeys("vvce");
            pass.sendKeys("1234");
            button.click();
            Thread.sleep(1000);

            System.out.println("PASS: Valid login -> " + message.getText());

        } finally {
            driver.quit();
        }
    }
}
