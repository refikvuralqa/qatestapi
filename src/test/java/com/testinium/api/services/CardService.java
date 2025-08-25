package com.testinium.api.services;

import com.testinium.api.core.BaseApi;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class CardService extends BaseApi {

    public Response getCards(String listId) {
        return given().spec(spec)
                .when().get("/lists/{id}/cards", listId)
                .then().statusCode(200)
                .extract().response();
    }

    public void deleteCardsByPrefix(String listId, String prefix) {
        Response all = getCards(listId);
        List<Map<String, Object>> cards = all.jsonPath().getList("$");

        for (Map<String, Object> card : cards) {
            String name = (String) card.get("name");
            String id = (String) card.get("id");
            if (name != null && name.startsWith(prefix)) {
                deleteCard(id);
            }
        }
    }

    public Response createCard(String listId, String name) {
        return given().spec(spec)
                .contentType(ContentType.JSON)
                .queryParam("idList", listId)
                .queryParam("name", name)
                .when().post("/cards")
                .then().statusCode(200)
                .extract().response();
    }

    public Response updateCard(String cardId, String newName) {
        return given().spec(spec)
                .contentType(ContentType.JSON)
                .queryParam("name", newName)
                .when().put("/cards/{id}", cardId)
                .then().statusCode(200)
                .extract().response();
    }

    public Response deleteCard(String cardId) {
        return given().spec(spec)
                .when().delete("/cards/{id}", cardId)
                .then().statusCode(200)
                .extract().response();
    }
}
