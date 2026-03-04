#Author: Robin
  #Language: en

  Feature: Find out the U de A offical page across the Google search Eng.
    As I like student I need to search to Udea Site portal to access to udea official site.

  Scenario: Search the udea official page across the Google search Eng.
    Given I am in the google page
    When I search U de A word in the Google search eng
    Then I can see the official udea link
