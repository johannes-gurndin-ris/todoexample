# todoexample

Minimale TODO-App (Spring Boot, In-Memory) als Wegwerf-Projekt für die KI-Demo.

## Vorhandene Endpoints
- `POST /todos` — Aufgabe anlegen (`{ "title": "..." }`), Titel darf nicht leer sein
- `GET /todos` — alle Aufgaben auflisten

## Starten
```bash
mvn spring-boot:run
```

## Tests
```bash
mvn test
```

## Demo-Aufgabe (im Plan-Mode eingeben)
> „Füge einen Endpoint hinzu, mit dem man eine Aufgabe als erledigt markieren kann. Halte dich an unsere Konventionen."

Löst aus:
1. **Skill** `todo-endpoint` (Hausregeln) wird gezogen
2. **Plan-Mode** zeigt den Plan, wartet auf Bestätigung
3. **Permission**-Abfrage beim Ausführen von `mvn test`

## Hinweis
Die Permissions in `.claude/settings.local.json` sind so gesetzt, dass Lesen/Bearbeiten
erlaubt ist, aber jeder Terminal-Befehl (z.B. `mvn test`) eine Rückfrage auslöst —
damit der „human in the loop"-Moment im Demo-Video sichtbar wird.
