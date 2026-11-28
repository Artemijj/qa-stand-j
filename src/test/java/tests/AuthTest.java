package tests;

import base.BaseApiTest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import net.datafaker.Faker;
import models.User;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;


public class AuthTest extends BaseApiTest {

    Faker faker = new Faker();
    String username = faker.name().fullName();
    String email = faker.internet().emailAddress();
    String password = faker.credentials().password();
    User user = new User(username, email, password);
    ObjectMapper mapper = new ObjectMapper();
    String json = mapper.writer(SerializationFeature.WRAP_ROOT_VALUE)
            .writeValueAsString(user);


    @Test
    public void createUserTest() {
        System.out.println("username - " + username);
        System.out.println("email - " + email);
        System.out.println("password - " + password);

        String token = given()
                .body(json)
                .post("/users")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .path("user.token");

        System.out.println("Token: " + token);
    }

    @Test
    public void busyEmailTest() {
        User user1 = new User("newuser", "newuser@example.com", "newpassword");
        User user2 = new User("newuser", "newuser@example.com", "newpassword");

        given()
                .body(mapper.writer(SerializationFeature.WRAP_ROOT_VALUE)
                        .writeValueAsString(user1))
                .post("/users");


        given()
                .body(mapper.writer(SerializationFeature.WRAP_ROOT_VALUE)
                        .writeValueAsString(user2))
                .post("/users")
                .then()
                .statusCode(422)
                .body("errors.username", hasItem("has already been taken"))
                .body("errors.email[0]", equalTo("has already been taken"));
    }
}
