Feature: Autentificarea utilizatorului in HapifyMe

  Background:
    Given utilizatorul deschide pagina de login "https://test.hapifyme.com/login_register.php"

  Scenario: Login cu succes folosind credentiale valide
    When utilizatorul introduce emailul "george.datcu@hotmail.com"
    And utilizatorul introduce parola "ParolaMeaSecreta"
    And utilizatorul apasa butonul de login
    Then utilizatorul ar trebui sa fie redirectionat catre "index.php"

  Scenario Outline: Login esuat cu credentiale invalide
    When utilizatorul introduce emailul "<email>"
    And utilizatorul introduce parola "<parola>"
    And utilizatorul apasa butonul de login
    Then utilizatorul ar trebui sa vada un mesaj de eroare "<mesaj_eroare>"

    Examples:
      | email                     | parola           | mesaj_eroare                    |
      | george.datcu@hotmail.com  | ParolaGresita123 | Email or password was incorrect |
      | gresit@email.com          | ParolaMeaSecreta | Email or password was incorrect |