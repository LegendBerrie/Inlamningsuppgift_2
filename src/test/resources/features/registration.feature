Feature: Registration


  Scenario Outline: Create a user correctly
    Given I am on the web page "file:///D:/Mjukvarutestare/Kurser/Testautomatisering%20och%20programmering/Inl%C3%A4mningsuppgift%202%20filer/Register.html" in the <Browser>
    When I fill the registration form with "<Date of Birth>", "<First Name>", "<Last Name>", "<Email>", "<Password>"
    And I submit the form
    Then I should see the registration confirmed message

    Examples:
      | Browser | Date of Birth | First Name | Last Name | Email                    | Password |
      | Chrome  | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   |
      | Firefox | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   |
      | Edge    | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   |


  Scenario Outline: Create a user with the wrong information
    Given I am on the web page "file:///D:/Mjukvarutestare/Kurser/Testautomatisering%20och%20programmering/Inl%C3%A4mningsuppgift%202%20filer/Register.html" in the <Browser>
    When I fill the registration form with "<Date of Birth>", "<First Name>", "<Last Name>", "<Email>", "<Password>", "<Confirm Password>"
    And I submit the form
    Then I should see a fail message

    Examples:
      | Browser | Date of Birth | First Name | Last Name | Email                    | Password | Confirm Password |
      | Chrome  | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   | hej123           |
      | Firefox | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   | hej123           |
      | Edge    | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   | hej123           |
      | Chrome  | 12/12/1990    | Lovisa     |           | lovisablomster@gmail.com | Hej123   | Hej123           |
      | Firefox | 12/12/1990    | Lovisa     |           | lovisablomster@gmail.com | Hej123   | Hej123           |
      | Edge    | 12/12/1990    | Lovisa     |           | lovisablomster@gmail.com | Hej123   | Hej123           |


  Scenario Outline: Create a user without accepting terms and conditions
    Given I am on the web page "file:///D:/Mjukvarutestare/Kurser/Testautomatisering%20och%20programmering/Inl%C3%A4mningsuppgift%202%20filer/Register.html" in the <Browser>
    When I fill the registration form with "<Date of Birth>", "<First Name>", "<Last Name>", "<Email>", "<Password>"
    And I submit the form without accepting terms and conditions
    Then I should see a fail message

    Examples:
      | Browser | Date of Birth | First Name | Last Name | Email                    | Password |
      | Chrome  | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   |
      | Firefox | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   |
      | Edge    | 12/12/1990    | Lovisa     | Blomster  | lovisablomster@gmail.com | Hej123   |

