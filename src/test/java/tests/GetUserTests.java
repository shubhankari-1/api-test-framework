package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * GET endpoint coverage: list users, fetch single user, and a not-found edge case.
 */
public class GetUserTests extends BaseTest {

    @Test(description = "Verify GET /users returns a paginated list with valid structure")
    public void testGetUserList() {
        givenJsonRequest()
            .queryParam("page", 2)
        .when()
            .get("/users")
        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .body("data", not(empty()))
            .body("data[0].id", notNullValue())
            .body("data[0].email", containsString("@"));
    }

    @Test(description = "Verify GET /users/{id} returns correct single user data")
    public void testGetSingleUser() {
        int userId = 2;

        givenJsonRequest()
        .when()
            .get("/users/" + userId)
        .then()
            .statusCode(200)
            .body("data.id", equalTo(userId))
            .body("data.email", notNullValue())
            .body("data.first_name", notNullValue())
            .time(lessThan(3000L)); // basic response-time assertion
    }

    @Test(description = "Edge case: GET a non-existent user should return 404")
    public void testGetUserNotFound() {
        givenJsonRequest()
        .when()
            .get("/users/9999")
        .then()
            .statusCode(404);
    }
}
