Feature: API calls for Create, GET and Delete item objects

  @create
  Scenario: Verify the item creation and validate the newly created item's details using GET call
    Given a "Apple MacBook Pro 16" item is created
    And is a "Intel Core i9" CPU model
    And has a price of "1849.99"
    When the request to add the item is made
    Then a 200 response code is returned
    And a "Apple MacBook Pro 16" is created
    Given newly created object "id" is saved in a variable
    When make a GET call to newly created ID
    Then a 200 response code is returned
    And I see below data in the response:
      | name       | Apple MacBook Pro 16 |
      | data.cpu   | Intel Core i9        |
      | data.price | 1849.99              |

  @getMultiItems
  Scenario: Validate objects api can return multiple items
    Given "objects" api request is available
    When the request to get "objects" is made
    Then a 200 response code is returned
    And 13 objects are returned in the response

  @getSpecificItem
  Scenario: Validate objects api can return item with id 5
    Given "objects" api request is available
    When the request to get "objects" with id 5 is made
    Then a 200 response code is returned
    And I see below data in the response:
      | name       | Samsung Galaxy Z Fold2 |
      | data.color | Brown                  |
      | data.price | 689.99                 |

  @405DeleteError
  Scenario: Validate reserved Ids can't be deleted
    Given "objects" api request is available
    When the request to delete "objects" with id 1 is made
    Then a 405 response code is returned
    And I see below data in the response:
      | error | 1 is a reserved id and the data object of it cannot be deleted. You can create your own new object via POST request and try to send a DELETE request with new generated object id. |

    # There is a typo in the error message, Dev needs to fix it
  @404GetError
  Scenario: Validate GET service returns error for non-existent Ids
    Given "objects" api request is available
    When the request to get "objects" with id 9999 is made
    Then a 404 response code is returned
    And I see below data in the response:
      | error | Oject with id=9999 was not found. |
