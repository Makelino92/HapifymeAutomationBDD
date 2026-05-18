package com.makelino92.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.makelino92.stepdefinitions",
        plugin = {"pretty", "html:target/cucumber-reports/report.html"},
        monochrome = true
)
public class TestRunner {
}