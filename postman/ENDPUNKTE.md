# Endpunkte

swagger ist nur unter `http://localhost:8080/swagger-ui/index.html` verfügbar, nicht auf `*/swagger-ui.html` 

| Methode | Pfad | Zweck |
|---|---|---|
| GET | /api/games | Alle Spiele holen |
| POST | /api/games | Neues Spiel erstellen |
| GET | /api/games/{id} | Ein Spiel nach ID holen |
| PUT | /api/games/{id} | Spiel ändern |
| DELETE | /api/games/{id} | Spiel löschen |
| GET | /api/games/search?title= | Spiele nach Titel suchen |
| GET | /api/steam/search?term= | Spiele auf Steam suchen |
| GET | /api/steam/game/{appId} | Spieldetails von Steam holen |