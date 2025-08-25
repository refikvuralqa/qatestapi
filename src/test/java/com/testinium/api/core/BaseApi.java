package com.testinium.api.core;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class BaseApi {
    protected static RequestSpecification spec;
    private static final Properties CFG = new Properties();

    static {
        // 1) Load properties from classpath config first
        try (InputStream is = BaseApi.class.getClassLoader().getResourceAsStream("config/config.properties")) {
            if (is != null) CFG.load(is);
        } catch (IOException ignored) {}

        // 2) Resolve with precedence: System property > Env var > config file > default
        String baseUri = get("baseUri", "https://api.trello.com/1");
        String key = get("TRELLO_KEY", null);
        String token = get("TRELLO_TOKEN", null);

        if (isBlank(key) || isBlank(token)) {
            System.err.println("[WARN] TRELLO_KEY/TRELLO_TOKEN bulunamadı veya boş. Lütfen environment, System property ya da config dosyasından sağlayın.");
        }

        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .log(LogDetail.URI);

        // Key/Token sadece doluysa ekle ki ?key&token gibi boş query oluşmasın
        if (!isBlank(key)) builder.addQueryParam("key", key);
        if (!isBlank(token)) builder.addQueryParam("token", token);

        spec = builder.build();

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    private static String get(String key, String defaultVal) {
        // System property
        String v = System.getProperty(key);
        if (!isBlank(v)) return v;
        // Env var
        v = System.getenv(key);
        if (!isBlank(v)) return v;
        // config/config.properties
        v = CFG.getProperty(key);
        if (!isBlank(v)) return v;
        return defaultVal;
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
