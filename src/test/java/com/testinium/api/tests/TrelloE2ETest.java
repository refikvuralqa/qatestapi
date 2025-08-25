package com.testinium.api.tests;

import com.testinium.api.services.BoardService;
import com.testinium.api.services.CardService;
import io.restassured.path.json.JsonPath;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TrelloE2ETest {

    private static final Logger log = LogManager.getLogger(TrelloE2ETest.class);
    private final BoardService boardService = new BoardService();
    private final CardService cardService = new CardService();

    private String boardId;
    private String listId;
    private String card1Id;
    private String card2Id;

    @Test
    @Order(1)
    void createBoard_andCards_thenUpdateOne_andCleanup() {
        // Board oluştur
        String boardName = "TestiniumCaseBoard_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        JsonPath board = boardService.createBoard(boardName).jsonPath();
        boardId = board.getString("id");
        Assertions.assertNotNull(boardId, "Board ID null!");

        // Listeleri getir (default listelerden ilkini kullan)
        List<?> lists = boardService.getLists(boardId).jsonPath().getList("$");
        Assertions.assertFalse(lists.isEmpty(), "Board listeleri gelmedi!");
        listId = boardService.getLists(boardId).jsonPath().getString("[0].id");
        Assertions.assertNotNull(listId, "List ID null!");

        // İki kart oluştur
        card1Id = cardService.createCard(listId, "Card-1").jsonPath().getString("id");
        card2Id = cardService.createCard(listId, "Card-2").jsonPath().getString("id");
        Assertions.assertNotNull(card1Id);
        Assertions.assertNotNull(card2Id);
        log.info("Kartlar oluşturuldu: {}, {}", card1Id, card2Id);

        // Random bir kartı güncelle
        String target = new Random().nextBoolean() ? card1Id : card2Id;
        String updatedName = "Card-updated";
        cardService.updateCard(target, updatedName);
        log.info("Güncellenen kart: {}", target);

        // Kartları sil
        cardService.deleteCardsByPrefix(listId, "Card-");
        log.info("Kartlar silindi: {}, {}", card1Id, card2Id);

        // Board'u sil
        boardService.deleteBoard(boardId);
        log.info("Board silindi: {}", boardId);
    }
}
