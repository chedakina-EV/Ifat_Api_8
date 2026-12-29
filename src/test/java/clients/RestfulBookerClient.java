package clients;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import models.CreateTokenBody;

import javax.security.auth.login.CredentialException;

import static io.restassured.RestAssured.given;

public class RestfulBookerClient {
    private final String BASE_URL = "https://restful-booker.herokuapp.com";

    private RequestSpecification baseSpecification() {
        return  given()
                .contentType("application/json")
                .log().all()
                .when();
    }

    public Response createToken(CreateTokenBody body) {
        return baseSpecification()
                .body(body)
                .post(BASE_URL + "/auth")
                .then()
                .log().all()
                .extract().response();
    }

    public Response getBookingIds() {
        return baseSpecification()
                .get(BASE_URL + "/booking")
                .then()
                .log().all()
                .extract().response();
    }

    public Response GetBooking(String id) {
        return baseSpecification()
                .get(BASE_URL + "/booking/" + id)
                .then()
                .log().all()
                .extract().response();
    }

    public Response createBooking() {
        return baseSpecification()
                .post(BASE_URL + "/booking")
                .then()
                .log().all()
                .extract().response();
    }

    public Response updateBooking(String id) {
        return baseSpecification()
                .put(BASE_URL + "/booking/" + id)
                .then()
                .log().all()
                .extract().response();
    }

    public Response partialUpdateBooking(String id) {
        return baseSpecification()
                .patch(BASE_URL + "/booking/" + id)
                .then()
                .log().all()
                .extract().response();
    }

    public Response deleteBooking(String id) {
        return baseSpecification()
                .delete(BASE_URL + "/booking/" + id)
                .then()
                .log().all()
                .extract().response();
    }

    public Response healthCheck(String id) {
        return baseSpecification()
                .delete(BASE_URL + "/ping")
                .then()
                .log().all()
                .extract().response();
    }
}
