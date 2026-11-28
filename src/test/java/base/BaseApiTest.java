package base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.TestInstance;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public abstract class BaseApiTest {

    @BeforeAll
    public void setUpBase() {
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri("http://localhost:3000")
                .setBasePath("/api")
                .setContentType(ContentType.JSON)
                .build();
    }

    protected RequestSpecification withAuth(String token) {
        return new RequestSpecBuilder()
                .addRequestSpecification(RestAssured.requestSpecification)
                .addHeader("Authorization", "Token " + token)
                .build();
    }
}
