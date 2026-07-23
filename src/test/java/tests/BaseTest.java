package tests;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

/**
 * Base class for all API test classes.
 * Centralizes the base URI and common request configuration so individual
 * test classes don't repeat setup — standard practice in a real framework.
 */
public class BaseTest {

    protected static final String BASE_URL = "https://reqres.in/api";

    // reqres.in now requires a real API key per request (free tier, sign up at reqres.in).
    // Read from an environment variable so the key is never hardcoded/committed —
    // this also mirrors how CI secrets and real-world credentials should be handled.
    protected static final String API_KEY = System.getenv("REQRES_API_KEY");

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = BASE_URL;
        if (API_KEY == null || API_KEY.isBlank()) {
            throw new IllegalStateException(
                "REQRES_API_KEY environment variable is not set. " +
                "Sign up for a free key at https://reqres.in and set it as an env variable " +
                "before running the tests."
            );
        }
    }

    protected RequestSpecification givenJsonRequest() {
        return RestAssured.given()
                .header("Content-Type", "application/json")
                .header("x-api-key", API_KEY);
    }
}
