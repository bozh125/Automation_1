@smoke
Feature: Admin Panel Authentication and Room Management

  Scenario: 01 Successful admin login with valid credentials
    Given the user is on the admin login page
    When the user logs in with username "admin" and password "password"
    Then the user should be redirected to the "/admin/rooms" page
    And the "Logout" button should be displayed
    And the room creation form should be visible

  Scenario Outline: 02 Successful creation of a new room in the admin panel
    Given the user is logged into the admin panel as "admin"
    When the user enters room number "<roomNumber>"
    And selects room type "<type>" and accessible option "<accessible>"
    And enters room price "<price>"
    And clicks the "Create" button
    Then the new room "<roomNumber>" with type "<type>" and price "<price>" should be displayed in the rooms list

    Examples:

      | roomNumber | type   | accessible | price |
      | 106        | Single | true       | 100   |
      | 208        | Double | false      | 150   |

  Scenario: 03 Successful logout from the admin panel
    Given the user is logged into the admin panel as "admin"
    When the user clicks the "Logout" button
    Then the user should be redirected to the main page
    And the "Admin" link should be displayed in the navigation bar
