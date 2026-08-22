Feature:  search functionality
  Scenario: search experience for product search for both Home and Offer Page
    Given user is on home page
    When user search for product <"Tom">
    And extract the actual name of the product
    Then search for same product on offer page and check if product exist