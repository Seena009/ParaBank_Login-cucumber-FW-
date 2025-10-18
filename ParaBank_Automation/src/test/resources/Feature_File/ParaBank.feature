Feature: Automate ParaBank website


  @Register
  Scenario Outline: Register new user successfully
    Given User launches Chrome browser and enter valid url
    And User opens the ParaBank registration page
    When User enters valid "<FirstName>", "<LastName>", "<Address>", "<City>", "<State>", "<ZipCode>", "<Phone>", and "<SSN>"
    And User enters "<Username>", "<Password>", and "<ConfirmPassword>"
    Then User clicks on Register button
    And User should see the registration confirmation message

  Examples:
    | FirstName | LastName | Address          | City      | State | ZipCode | Phone    | SSN | Username | Password | ConfirmPassword |
    | LeGit      | GoD      | 1st Cross Japan | Kasukabi  | Delhi | 578014  | 854112263| 541 | god13 | Legit123 | Legit123 |
    



 @Login
 Scenario Outline: Validate login credential
  Given User enter browser and enter valid url
  Then user enter valid "<Username>" and "<Password>"
  Then user clicks on login button
  Then user enter homepage
  Then User closes the browser
  
  Examples:
  | Username | Password |
  | god134 | Legit1234 |
  | Legit123 | god13 |
  | god13 | Legit123 |
  
  
 
 

  
  


    