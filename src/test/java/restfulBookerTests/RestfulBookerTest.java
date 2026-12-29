package restfulBookerTests;

import clients.RestfulBookerClient;
import io.restassured.response.Response;
import models.CreateTokenBody;
import org.testng.annotations.Test;
import validators.Validator;

public class RestfulBookerTest {

    @Test
    public void postCreateTokenSuccess() {
        CreateTokenBody body = new CreateTokenBody("admin", "password123");
        Response response = new RestfulBookerClient().createToken(body);
        new Validator(response)
                .validateStatusCode(200)
                .validateJsonSchema("schemas/auth_create_token.json");
    }

    @Test
    public void postCreateTokenInvalidUser() {
        CreateTokenBody body = new CreateTokenBody("InvalidName", "password123");
        Response response = new RestfulBookerClient().createToken(body);
        new Validator(response)
                .validateStatusCode(200)
                .validateFieldEquals("reason", "Bad credentials");
    }
}
