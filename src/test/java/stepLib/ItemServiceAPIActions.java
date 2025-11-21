package stepLib;

import io.cucumber.core.internal.com.fasterxml.jackson.core.JsonProcessingException;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.JsonNode;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.path.json.JsonPath;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import org.json.JSONString;
import org.junit.Assert;


import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.Assert.assertThat;


public class ItemServiceAPIActions {

    private static String JsonResourcePath;
    private static String BASE_URL;
    private static String URI;
    private static HashMap<String, String> headers = new HashMap<>();
    private static Response response;
    private static JsonPath jsonPathEvaluator;

    //Any required setup Data can be set in this method
    public void setUp() {
        JsonResourcePath = "src/test/resources/testData/";
        BASE_URL = "https://api.restful-api.dev/";
        URI = "objects";
    }

    //Clean the test data after test execution
    public void tearDown() {
        System.out.println("Scenario Execution has finished successfully");
    }

    public static String readRequestBody(String fileName) {
        String content = null;
        try (Stream<String> lines = Files.lines(Paths.get(JsonResourcePath + fileName))) {
            content = lines.collect(Collectors.joining(System.lineSeparator()));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return content;
    }

    public void prepareGetObjectsRequestHeaders() {
        headers.put("Content-Type", "json");

    }

    public Response createItemObject(String requestBody) {
        // Make POST request to API resource
        return RestAssured.given()
                .baseUri(BASE_URL)
                .basePath(URI)
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post();
    }

    public Response getItemObject(String objectId) {
        // Make GET request to API resource
        return RestAssured.given()
                .baseUri(BASE_URL)
                .basePath(URI + "/" + objectId)
                .contentType(ContentType.JSON)
                .when()
                .get();
    }

    public Response getAllObjects(String uriValue) {
        // Make GET request to API resource
        return RestAssured.given()
                .baseUri(BASE_URL)
                .basePath(uriValue)
                .contentType(ContentType.JSON)
                .when()
                .get();
    }

    public Response deleteObject(String uriValue) {
        // Make GET request to API resource
        return RestAssured.given()
                .baseUri(BASE_URL)
                .basePath(uriValue)
                .contentType(ContentType.JSON)
                .when()
                .delete();
    }

    public void assertJsonResponse(Response response, Map<String, String> expectedResult) {
        jsonPathEvaluator = response.jsonPath();

        expectedResult.entrySet().forEach(entry -> {
            String actualValue = jsonPathEvaluator.getString(entry.getKey());
            String expectedValue = entry.getValue();
            assertThat("Asserting gql response - ", actualValue, containsString(expectedValue));
        });
    }

    public void assertObjectsCount(Response response, int expectedCount) {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode arrayNode = null;
        try {
            arrayNode = mapper.readTree(response.getBody().asString());
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        // Assert that the array node has expected number of records
        Assert.assertEquals(expectedCount, arrayNode.size());
    }

}
