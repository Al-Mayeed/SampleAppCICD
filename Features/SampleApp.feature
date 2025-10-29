Feature: Sample App Functionality
  Scenario: Input username,password and verify welcome message
    Given I lunch the browser
    And I open the Sample App page
    When I set userName as "Mayeed"
    And I set password as "pwd"
    And I click on Login button
    Then I observe the Welcome Message
