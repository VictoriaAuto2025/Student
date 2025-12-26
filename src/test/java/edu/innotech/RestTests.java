package edu.innotech;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;


public class RestTests {

    // ============= GET /student/{id} =============
    @Test
    public void test_1() {
        int id = 1;
        RestAssured.given()
                .baseUri("http://localhost:8080/student/" + id)
                .contentType(ContentType.JSON)
                .when()
                .get()
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(id));
    }
    @Test
    public void test_2() {
        int id = 999999;
        RestAssured.given()
                .baseUri("http://localhost:8080/student/" + id)
                .contentType(ContentType.JSON)
                .when()
                .get()
                .then()
                .statusCode(404);
    }
    // ============= POST /student =============
    @Test
    public void test_3() {
        String requestBody = "{ \"id\": 999, \"name\": \"НовыйСтудент\", \"marks\": [5] }";
        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post()
                .then()
                .statusCode(201)
                .contentType(ContentType.JSON);
    }
    @Test
    public void test_4() {
        String requestBody = "{ \"id\": 1, \"name\": \"ОбновлённыйСтудент\", \"marks\": [4, 5] }";
        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post()
                .then()
                .statusCode(201)
                .contentType(ContentType.JSON);
    }
    @Test
    public void test_5() {
        String requestBody = "{ \"id\": null, \"name\": \"АвтоСтудент\", \"marks\": [] }";
        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post()
                .then()
                .statusCode(201)
                .contentType(ContentType.JSON);
    }
    @Test
    public test_6() {
        String requestBody = "{ \"id\": 100, \"name\": \"\", \"marks\": [3] }";
        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post()
                .then()
                .statusCode(400);
    }
    // ============= DELETE /student/{id} =============
    @Test
    public void test_7() {
        int existingId = 1;
        RestAssured.given()
                .baseUri("http://localhost:8080/student/" + existingId)
                .contentType(ContentType.JSON)
                .when()
                .delete()
                .then()
                .statusCode(200);
    }
    @Test
    public void test_8() {
        int nonExistentId = 999999;
        RestAssured.given()
                .baseUri("http://localhost:8080/student/" + nonExistentId)
                .contentType(ContentType.JSON)
                .when()
                .delete()
                .then()
                .statusCode(404);
    }
    // ============= GET /topStudent =============
    @Test
    public void test_9() {
        RestAssured.given()
                .baseUri("http://localhost:8080/topStudent")
                .contentType(ContentType.JSON)
                .when()
                .get()
                .then()
                .statusCode(200)
                .body(is(emptyOrNullString()));
    }
    @Test
    public void test_10() {
        String requestBody = "{ \"id\": 500, \"name\": \"БезОценок\", \"marks\": [] }";
        RestAssured.given()
                .baseUri("http://localhost:8080/student")
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post()
                .then()
                .statusCode(201);
        RestAssured.given()
                .baseUri("http://localhost:8080/topStudent")
                .contentType(ContentType.JSON)
                .when()
                .get()
                .then()
                .statusCode(200)
                .body(is(emptyOrNullString()));
    }
    @Test
    public void test_11() {
        String student1 = "{ \"id\": 600, \"name\": \"Алексей\", \"marks\": [5, 5, 5] }";
        String student2 = "{ \"id\": 601, \"name\": \"Мария\", \"marks\": [4, 5] }";
        RestAssured.given().baseUri("http://localhost:8080/student").contentType(ContentType.JSON).body(student1).post();
        RestAssured.given().baseUri("http://localhost:8080/student").contentType(ContentType.JSON).body(student2).post();
        RestAssured.given()
                .baseUri("http://localhost:8080/topStudent")
                .contentType(ContentType.JSON)
                .when()
                .get()
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(600))
                .body("name", equalTo("Алексей"));
    }
    @Test
    public void test_12() {
        String student1 = "{ \"id\": 700, \"name\": \"Петр\", \"marks\": [5, 5] }";
        String student2 = "{ \"id\": 701, \"name\": \"Елена\", \"marks\": [5, 5] }";
        RestAssured.given().baseUri("http://localhost:8080/student").contentType(ContentType.JSON).body(student1).post();
        RestAssured.given().baseUri("http://localhost:8080/student").contentType(ContentType.JSON).body(student2).post();
        RestAssured.given()
                .baseUri("http://localhost:8080/topStudent")
                .contentType(ContentType.JSON)
                .when()
                .get()
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("$", instanceOf(java.util.List.class))
                .body("size()", equalTo(2))
                .body("id", hasItems(700, 701))
                .body("name", hasItems("Петр", "Елена"));
    }
}


