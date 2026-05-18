package com.makelino92.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    @Given("utilizatorul deschide pagina de login {string}")
    public void utilizatorul_deschide_pagina_de_login(String url) {
        System.out.println("--- PAS: Se deschide pagina de login: " + url);
    }

    @When("utilizatorul introduce emailul {string}")
    public void utilizatorul_introduce_emailul(String email) {
        System.out.println("--- PAS: Se introduce email-ul: " + email);
    }

    @And("utilizatorul introduce parola {string}")
    public void utilizatorul_introduce_parola(String parola) {
        System.out.println("--- PAS: Se introduce parola: " + parola);
    }

    @And("utilizatorul apasa butonul de login")
    public void utilizatorul_apasa_butonul_de_login() {
        System.out.println("--- PAS: Se apasa butonul de Login");
    }

    @Then("utilizatorul ar trebui sa fie redirectionat catre {string}")
    public void utilizatorul_ar_trebui_sa_fie_redirectionat_catre(String pagina) {
        System.out.println("--- PAS: Se verifica redirectionarea catre: " + pagina);
    }

    @Then("utilizatorul ar trebui sa vada un mesaj de eroare {string}")
    public void utilizatorul_ar_trebui_sa_vada_un_mesaj_de_eroare(String mesaj) {
        System.out.println("--- PAS: Se verifica afisarea mesajului de eroare: " + mesaj);
    }
}