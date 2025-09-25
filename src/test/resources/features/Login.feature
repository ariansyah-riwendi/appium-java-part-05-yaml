@Login
Feature: Login

  @LoginSuccessfully
  Scenario: Login Successfully
    Given user is on the login page
    When user input username "standard_user"
    And user input password "secret_sauce"
    And user click login
    Then user is on the dashboard