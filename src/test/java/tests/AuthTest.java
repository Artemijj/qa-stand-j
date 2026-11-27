package tests;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import net.datafaker.Faker;
import org.example.models.User;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AuthTest {

    Faker faker = new Faker();
    String username = faker.name().fullName();
    String email = faker.internet().emailAddress();
    String password = faker.credentials().password();
    User user = new User(username, email, password);
    ObjectMapper mapper = new ObjectMapper();
    String json = mapper.writer(SerializationFeature.WRAP_ROOT_VALUE)
            .writeValueAsString(user);


    @BeforeAll
    public void setUp() {
//        RestAssured.baseURI = "http://localhost:3000";
//        RestAssured.basePath = "api";
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri("http://localhost:3000")
                .setBasePath("/api")
                .setContentType(ContentType.JSON)
                .build();
    }

    @Test
    public void createUserTest() {
        System.out.println("username - " + username);
        System.out.println("email - " + email);
        System.out.println("password - " + password);

        String token = given()
                .contentType(ContentType.JSON)
                .body(json)
                .post("/users")
                .then()
                .log().all()
                .statusCode(201)
                .extract()
                .path("user.token");

        System.out.println("Token: " + token);
    }
}
