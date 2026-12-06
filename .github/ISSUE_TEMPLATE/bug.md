---
name: Fehlerbericht
about: Ein Fehler im Verhalten des Service
labels: bug
---
**Titel**: Suche ohne Titel und ID mit Buchstaben geben 500 statt 400

**Schritte**:
1. Backend starten (Commit 773baf8, Profil h2): `./mvnw spring-boot:run -Dspring-boot.run.profiles=h2`
2. `curl -i http://localhost:8080/api/games/search` aufrufen (ohne title)
3. `curl -i http://localhost:8080/api/games/abc` aufrufen

**Erwartet**:
400 Bad Request, ist ja ein Fehler vom Client. Am besten mit einer Meldung, was falsch ist.

**Tatsächlich**:
Kommt bei beiden 500 zurück, nur mit «Ein interner Fehler ist aufgetreten». Man weiss also nicht, was man falsch gemacht hat.

**Umgebung**: Backend, Port 8080, Commit 773baf8, Java 26

**Schweregrad**: mittel, weil man als Benutzer nicht sieht, was falsch ist. Sonst läuft aber alles.

**Test, der den Fehler beweist**:
- GET /api/games/search ohne title → 400 erwartet
- GET /api/games/abc → 400 erwartet