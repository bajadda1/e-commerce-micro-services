package com.bajadda.productservice;

import io.restassured.RestAssured;
import lombok.extern.slf4j.Slf4j;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.MongoDBContainer;

@Import(TestcontainersConfiguration.class)
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@Slf4j
class ProductServiceApplicationTests {

  @LocalServerPort
  private Integer port;
  @Autowired
  private MongoDBContainer mongoDBContainer;

  @BeforeEach
  void setup() {
    log.info("Setting up test uri");
    RestAssured.baseURI = "http://localhost";
    RestAssured.port=port;
  }

  @Test
  void shouldCreatProduct() {
    String requestBody = """
        {
          "name": "Test Product",
          "description": "This is a test product",
          "price": 99.99
        }
        """;
    RestAssured.given()
        .header("Content-Type", "application/json")
        .body(requestBody)
        .when()
        .post("/api/products")
        .then()
        .statusCode(200)
        .body("id", Matchers.notNullValue())
        .body( "name", Matchers.equalTo("Test Product"))
        .body("description", Matchers.equalTo("This is a test product"))
        .body("price", Matchers.equalTo(99.99f));
  }

}
