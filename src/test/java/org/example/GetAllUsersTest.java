package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class GetAllUsersTest {

    @BeforeTest
    public void setUp() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        RestAssured.basePath = "/posts";
    }

    @Test
    public void getAllTestUser() //GET
    {
        RequestSpecification request = RestAssured.given();
        request =request.contentType(ContentType.JSON);
//      request.log().all();
        Response res=request.get("/1");
        System.out.println(res.asPrettyString());
    }

    @Test
    public void postTestUser()  //POST
    {
        RequestSpecification request = RestAssured.given();
        String json = "{\n" +
                "    \"title\": \"foo\",\n" +
                "    \"body\": \"bar\",\n" +
                "    \"userId\": 1\n" +
                "}";

        RequestSpecification request1 = request.contentType(ContentType.JSON);
        request1 =request1.body(json);
        Response res = request1.post();
        System.out.println(res.asPrettyString());
    }

    @Test
    public void updateTestUser() //PUT
    {
        RequestSpecification request = RestAssured.given();
        String json = "{\n" +
                "    \"id\": 10,\n" +
                "    \"title\": \"foo\",\n" +
                "    \"body\": \"PUT Example\",\n" +
                "    \"userId\": 1\n" +
                "  }";

        RequestSpecification request1 = request.contentType(ContentType.JSON);
        request1 =request1.body(json);
        Response res = request1.put("/10");
        System.out.println(res.asPrettyString());
    }
}
