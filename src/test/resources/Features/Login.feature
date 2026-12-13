Feature:Login

  Scenario Outline: Successful login to Ndosi website with valid credentials
    Given the user is on the login page
    And I click on the login button
    And i enter username <username>
    And i enter password <password>
    Then i click on the submit button
    Then i should be logged in successfully

    Examples:
      | username | password |
      | user1    | pass1    |
      | user2    | pass2    |