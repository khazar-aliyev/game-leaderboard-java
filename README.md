# Game Leaderboard (Java)

A console app for managing several games, each with its own leaderboard sorted from highest to lowest score.

## Classes

- `Player`: ID, name and score, with validation in the setters. Two players are equal if their IDs match.
- `Game`: holds up to 50 players in an `ArrayList<Player>` and keeps them in score order.
- `Lab08GameApp`: the menu and `main` method.

## Features

- Create and select games
- Add players and update scores
- Remove players below a score threshold
- Find a player by ID or name
- Display the leaderboard

## Run

```bash
javac *.java
java Lab08GameApp
```
