package com.makelino92.pages;

import org.openqa.selenium.By;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    public void deschidePagina(String url) {
        open(url);
    }

    public void introduceEmail(String email) {
        $(By.name("email")).setValue(email);
    }

    public void introduceParola(String parola) {
        $(By.name("password")).setValue(parola);
    }

    public void apasaButonLogin() {
        $(By.xpath("//button[@type='submit']")).click();
    }
}