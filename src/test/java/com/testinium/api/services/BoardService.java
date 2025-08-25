package com.testinium.api.services;

import com.testinium.api.core.BaseApi;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BoardService extends BaseApi {

    public Response createBoard(String name) {
        return given().spec(spec)
                .contentType(ContentType.JSON)
                .queryParam("name", name)
                .when().post("/boards")
                .then().statusCode(200)
                .extract().response();
    }

    public Response deleteBoard(String boardId) {
        return given().spec(spec)
                .when().delete("/boards/{id}", boardId)
                .then().statusCode(200)
                .extract().response();
    }

    public Response getLists(String boardId) {
        return given().spec(spec)
                .when().get("/boards/{id}/lists", boardId)
                .then().statusCode(200)
                .extract().response();
    }
}
