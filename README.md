# API Automation - Trello

Rest-Assured + JUnit 5 + Log4j2 ile Trello API senaryosu.

## Ön Koşul
- Trello'ya giriş yapın.
- `https://trello.com/app-key` üzerinden **Key**'inizi alın.
- Aynı sayfadaki yönlendirme ile Token oluşturun.

Aşağıdaki environment değişkenlerini tanımlayın (veya `config.properties` içine yazın):
```bash
export TRELLO_KEY=yourKey
export TRELLO_TOKEN=yourToken
```

## Senaryo
1. Board oluştur.
2. Board üzerindeki **ilk liste** için iki adet kart oluştur.
3. Kartlardan birini **random** güncelle (adını değiştir).
4. Kartları sil.
5. Board'u sil.

## Çalıştırma
```bash
mvn -q -Dtest=TrelloE2ETest test
```
