package validators;

import io.restassured.response.Response;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.equalTo;

public class Validator {
    private Response response;
    private String root = "";

    public Validator(Response response) {
        this.response = response;
    }

    public Validator validateStatusCode(Integer expected) {
        response
                .then()
                .statusCode(expected);
        return this;
    }

    public Validator validateJsonSchema(String path) {
        response
                .then()
                .body(matchesJsonSchemaInClasspath(path));
        return this;
    }

    public Validator validateFieldEquals(String path, String expected) {
        response
                .then()
                .body(path,equalTo(expected));
        return this;
    }
}
