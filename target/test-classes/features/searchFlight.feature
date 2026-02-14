Feature: Flight booking on BlazeDemo
Scenario: User searches and purchases a flight
 Given user is on homepage
 When user selects departure city
 And user selects destination city
 And user clicks find flights
 And user chooses the first flight
 Then booking confirmation page should open