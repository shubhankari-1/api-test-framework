package tests;

import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.*;

/**
 * PUT and DELETE endpoint coverage for the user resource.
 */
public class UpdateDeleteUserTests extends BaseTest {

    @Test(description = "Verify PUT /users/{id} updates an existing user")
    public void testUpdateUser() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("name", "Shubhankari Dash");
        payload.put("job", "Senior QA Engineer");

        givenJsonRequest()
            .body(payload)
        .when()
            .put("/users/2")
        .then()
            .statusCode(200)
            .body("job", equalTo("Senior QA Engineer"))
            .body("updatedAt", notNullValue());
    }

    @Test(description = "Verify DELETE /users/{id} removes a user and returns 204")
    public void testDeleteUser() {
        givenJsonRequest()
        .when()
            .delete("/users/2")
        .then()
            .statusCode(204);
    }
}
