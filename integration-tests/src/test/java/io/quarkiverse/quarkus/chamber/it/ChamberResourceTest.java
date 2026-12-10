package io.quarkiverse.quarkus.chamber.it;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class ChamberResourceTest {

    @Test
    public void testHelloEndpoint() {
        given()
                .when().get("/chamber")
                .then()
                .statusCode(200)
                .body(is("Hello chamber"));
    }
}
