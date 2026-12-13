# Testbericht backend

Datum: 13.12.2026
Commit: e54df867aeb90af623dbede68a819503cdb0bbfd
Pipeline: grün

## Umfang
- Geprüft: Controller Layer
- Nicht geprüft: Service, Datenbank, Frontend

## Ergebnis
Maven: 25 Tests, 0 Failures, 0 Errors, 0 Skipped.

GameControllerTest:
- Liste aller Spiele → 200, 2 Spiele → ok
- Suche «halo» → 200, Titel Halo → ok
- Unbekannte ID 99 → 404 → ok

GameApiIntegrationTest:
- Alle Spiele → 200, nicht leer → ok
- Suche mit Treffer → 1 Spiel → ok
- Suche ohne Treffer → leere Liste → ok
- Unbekannte ID → 404 → ok

GameBadgesTest:
- Letzte Woche erschienen → neu → ok
- Vor einem Jahr erschienen → nicht neu → ok

## Offene Fehler
- Falsche Anfragen (Suche ohne title, ID «abc») geben 500 statt 400
  - Schweregrad: mittel
  - Wo: Exception-Handler
- Steam-Controller hat keine Tests
  - Schweregrad: mittel
  - Wo: SteamController

## Zahlen
- Abdeckung: 56 % (GameController: 27 %)
- Durchlaufquote: 25 von 25 Tests ausgeführt = 100 %
- Erfolgsquote: 25 von 25 Tests bestanden = 100 %
- Fehlerdichte: 2 Fehler / 8 Klassen = 0.25 Fehler pro Klasse

## Empfehlung
Es sind zwar alle 25 Tests grün, jedoch ist der GameCOntroller nur zu 27 % getestet. Zusätzlich gibt es noch offene Issues -> siehe Github. Deshalb nicht freigegeben.