package steps;

import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import org.junit.Assert;
import stepLib.ItemServiceAPIActions;
import io.cucumber.java.Before;
import io.cucumber.java.After;

import java.util.HashMap;
import java.util.Map;

public class ItemServiceSteps {
    private static Response response;
    private String itemName;
    private String newItemID;

    ItemServiceAPIActions itemServiceAPIActions = new ItemServiceAPIActions();
    private String requestBody;

    @Before
    public void beforeScenario(Scenario scenario) {
        //Any required setup Data can be set here
        System.out.println("Scenario Title - " + scenario.getName() + ", Tag" + scenario.getSourceTagNames() + " -----");
        itemServiceAPIActions.setUp();
    }

    @After
    public void AfterScenario(Scenario scenario) {
        //Any required setup Data can be set here

        itemServiceAPIActions.tearDown();
    }

    @Given("a {string} item is created")
    public void a_item_is_created(String name) {
        requestBody = ItemServiceAPIActions.readRequestBody("createItem.json");
        requestBody = requestBody.replace("ITEM_NAME", name);
    }

    @And("is a {string} CPU model")
    public void is_a_cpu_model(String cpuModel) {
        requestBody = requestBody.replace("CPU_MODEL", cpuModel);
    }

    @And("has a price of {string}")
    public void has_a_price_of(String price) {
        requestBody = requestBody.replace("PRICE", price);
    }

    @When("the request to add the item is made")
    public void the_request_to_add_the_item_is_made() {
        // response from a POST API call
        response = itemServiceAPIActions.createItemObject(requestBody.toString());
    }

    @Then("a {int} response code is returned")
    public void a_response_code_is_returned(int code) {
        Assert.assertEquals(code, response.getStatusCode());
    }

    @And("a {string} is created")
    public void a_item_is_created_and_verified(String expectedName) {
        String actualName = response.jsonPath().getString("name");
        Assert.assertEquals(expectedName, actualName);
    }

    @Given("newly created object {string} is saved in a variable")
    public void newly_created_object_is_saved_in_a_variable(String id) {
        newItemID = response.jsonPath().getString(id);
    }

    @When("make a GET call to newly created ID")
    public void make_a_get_call_to_newly_created_id() {
        // response from a GET API call
        response = itemServiceAPIActions.getItemObject(newItemID);
        System.out.println("printing response" + response.asString());
    }

    @Then("I see below data in the response:")
    public void i_see_below_data_in_the_response(Map<String, String> table) {
        final Map<String, String> expectedResult = new HashMap<String, String>(table);
        itemServiceAPIActions.assertJsonResponse(response, expectedResult);
    }

    @Then("I see below error in the response:")
    public void i_see_below_error_in_the_response(Map<String, String> table) {
        final Map<String, String> expectedResult = new HashMap<String, String>(table);
        itemServiceAPIActions.assertJsonResponse(response, expectedResult);
    }

    @Given("{string} api request is available")
    public void api_request_is_available(String string) {
        itemServiceAPIActions.prepareGetObjectsRequestHeaders();
    }

    @When("the request to get {string} is made")
    public void the_request_to_get_is_made(String uri) {
        response = itemServiceAPIActions.getAllObjects(uri);
    }
    @When("the request to get {string} with id {int} is made")
    public void the_request_to_get_with_id_is_made(String uri, int requiredObjectId) {
        String requiredUri = uri + "/" + requiredObjectId;
        response = itemServiceAPIActions.getAllObjects(requiredUri);
    }

    @When("the request to delete {string} with id {int} is made")
    public void the_request_to_delete_with_id_is_made(String uri, int requiredObjectId) {
        String requiredUri = uri + "/" + requiredObjectId;
        response = itemServiceAPIActions.deleteObject(requiredUri);
    }

    @Then("{int} objects are returned in the response")
    public void a_list_of_objects_are_returned_in_the_response(int count) {
        // Write code here that turns the phrase above into concrete actions
        itemServiceAPIActions.assertObjectsCount(response, count);
    }
}