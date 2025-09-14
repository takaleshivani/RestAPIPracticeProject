package org.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.*;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class APICodingChallenges {

    @BeforeTest
    public void pre_requisite()
    {
        RestAssured.baseURI="https://reqres.in/api";
    }

    //Problem 1: Hit the endpoint /users and verify that all returned users have unique IDs.
    @Test
    public void problem1()
    {
        Response res = given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users?page=1");

        System.out.print(res.asPrettyString());
        List<Integer> listOfUsers = res.jsonPath().getList("data.id");
        Set<Integer> setOfUsers = new HashSet<>(listOfUsers);
        Assert.assertEquals(listOfUsers.size(),setOfUsers.size(),"Duplicate IDs exists");
    }

    //Problem 2: First create a user with POST /users, then fetch the same user  with GET /users/{id} and validate name
    @Test
    public void problem2()
    {
        Response res=given()
                .header("x-api-key", "reqres-free-v1")
                .body("{\"name\":\"Shivani\",\"job\":\"QA\"}")
                .when()
                .post("/users");
        int id = res.jsonPath().getInt("id");
        System.out.print(id);
        Response res1=given()
                .header("x-api-key", "reqres-free-v1")
                .pathParams("id",id)
                .when()
                .get("https://reqres.in/api/users/{id}");
        System.out.println(res1.getStatusCode());
    }

    //Problem 3 : Validate JSON Scehma
    @Test
    public void problem3()
    {
        //Solution : Use JsonSchemaValidator from RestAssured
                given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users?page=1")
                .then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath("userScehma.json"))
                        .log();
    }

    //Problem 4 : Validate Response Time
    @Test
    public void problem4()
    {
        //Solution : use time method and dependecy for hamcrest
        given()
                .header("x-api-key", "reqres-free-v1")
                .when()
                .get("/users?page=1")
                .then()
                .time(lessThan(5000L));
    }
}
