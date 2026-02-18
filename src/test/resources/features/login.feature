Feature: Login Functionality

  Scenario: Valid login to SauceDemo

    Given User launches the browser
    When User opens the application
    And User enters username "standard_user"
    And User enters password "secret_sauce"
    And User clicks on login button
    Then User should be redirected to dashboard