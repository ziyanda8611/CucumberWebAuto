Feature: User login and navigate to web auto basic form

    Scenario Outline: Successful login with valid credentials and navigate to web auto basic form
        Given I am on the login page
        When I enter valid username <username>
        And I enter valid password <password>
        And I click the login button
        Then I should be logged in successfully
#        When I select learn from the menu
#        And I chose learning material from the dropdown
#        Then I should see the web auto basic form task bar
#        When I click on web auto basic form button
#        Then I should be navigated to the Selenium Practice Form page

      Examples:
        | username              | password   |
        | ziyanda8611@gmail.com | Zihle@2010 |