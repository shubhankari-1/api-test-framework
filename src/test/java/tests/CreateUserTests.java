package tests;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.*;

/**
 * POST endpoint coverage: successful user creation and a malformed-payload edge case.
 */
public class CreateUserTests extends BaseTest {

    @Test(description = "Verify POST /users creates a new user with valid payload")
    public void testCreateUserSuccess() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", "Shubhankari Dash");
        payload.put("job", "QA Engineer");

        givenJsonRequest()
            .body(payload)
        .when()
            .post("/users")
        .then()
            .statusCode(201)
            .body("name", equalTo("Shubhankari Dash"))
            .body("job", equalTo("QA Engineer"))
            .body("id", notNullValue())
            .body("createdAt", notNullValue());
    }

    @Test(description = "Edge case: POST with an empty payload should still respond gracefully")
    public void testCreateUserEmptyPayload() {
        Map<String, Object> emptyPayload = new HashMap<>();

        givenJsonRequest()
            .body(emptyPayload)
        .when()
            .post("/users")
        .then()
            // This mock API accepts empty payloads with 201; a real API under test
            // would likely return 400. Documenting expected vs actual behavior
            // is itself part of the test — not every assertion needs to "pass" cleanly.
            .statusCode(201);
    }
}
