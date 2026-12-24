# Game Leaderboard (Java)

A console app for managing several games, each with its own leaderboard sorted from highest to lowest score.

## Features

- Create and select games
- Add players and update scores
- Remove players below a score threshold
- Find a player by ID or name
- Display the leaderboard

## How the code works

### `Player`
Stores one player's ID, name and score in private fields. The constructor calls the setters, so the same validation runs everywhere: a negative score becomes 0 and an empty name becomes "Unknown". `equals` compares players by ID.

### `Game`
Holds up to 50 players in an `ArrayList<Player>` and keeps the list sorted at all times.

- `insertPlayer` rejects invalid data and duplicate IDs, then walks down the list to find the right position. No separate sort is needed.
- `updateScore` removes the player and inserts them again at the position for the new score.
- `removeBelow` loops from the end of the list, so removing a player doesn't shift the ones still to be checked.
- `findPlayer` and `searchPlayerByName` are linear searches that return the index, or -1 if there is no match.

### `Lab08GameApp`
Contains `main` and two nested menus: one for choosing a game and one for managing the selected game.

## OOP concepts used

- **Encapsulation**: private fields with getters and validating setters
- **Composition**: a `Game` has many `Player` objects
- **Method overriding**: `equals` and `toString` in `Player`

## Run

```bash
javac *.java
java Lab08GameApp
```
