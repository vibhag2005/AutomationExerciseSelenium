package com.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class AutomationExerciseTest {

    public static void main(String[] args) {

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/snap/firefox/current/usr/lib/firefox/firefox");

        WebDriver driver = new FirefoxDriver(options);

        driver.get("https://automationexercise.com/");
        driver.manage().window().maximize();

        System.out.println("Title: " + driver.getTitle());

        driver.quit();
    }
}
