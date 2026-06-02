---
name: todo-endpoint
description: Konventionen zum Anlegen oder Ändern eines REST-Endpoints in der TODO-App. Nutzen, wenn ein Endpoint, Controller oder eine Validierung hinzugefügt/geändert wird.
---

# Endpoint-Konventionen (TODO-App)

Beim Anlegen oder Ändern eines Endpoints immer einhalten:

## Struktur
- Controller in `controller/`, Logik in `service/`, keine Logik im Controller
- DTOs für Request/Response, keine Entities nach außen geben

## Validierung
- Eingaben mit `@Valid` + Bean-Validation prüfen
- Titel darf nicht leer sein (`@NotBlank`)
- bei ungültiger Eingabe: HTTP 400 mit klarer Fehlermeldung

## Tests
- für jeden neuen/geänderten Endpoint mindestens ein Test
- ein Happy-Path + ein Fehlerfall (ungültige Eingabe)

## Abschluss
- Tests ausführen, bevor als fertig gemeldet wird
- Commit-Format: `<Jira-Issue> - <Kurzbeschreibung> - <Commit-Message>`
