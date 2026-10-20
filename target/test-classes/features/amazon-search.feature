@amazon-search
Feature: Amazon India product search

  Scenario Outline: Search Amazon India for an item
    Given Initialize Chrome browser
    And Open Amazon India
    When I search Amazon for "<item>"
    Then I should see search results for "<item>"

    Examples:
      | item               |
      | wireless headphones |
      | laptop              |
