Feature: Info Visibality
   @Smoke
  Scenario: user can see info as per interest
    Given user is on the HomePage
    When user Click on Archive option valid username and password
    And clicks on the required information Button
    Then user should be redirected to the Information Page
