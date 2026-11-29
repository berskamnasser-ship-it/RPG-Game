# RPG Game (Java)

A simple console-based RPG written in Java as a single file (`game.java`).
Pick a hero, explore the world, fight monsters, collect gold and experience, and try to find the **Legendary Artifact** to win the game.

---

## How to Run

Requirements: Java 11 or newer.

```bash
javac game.java
java game
```

Or run directly without compiling:

```bash
java game.java
```

> The file must stay named `game.java` because the class is named `game`.

---

## Game Overview

1. Enter your hero's name and choose a hero class.
2. From the main menu, you can explore, view stats, visit the shop, or exit.
3. Exploring can lead to a **monster battle** or to the **Legendary Artifact** (victory).
4. Winning a battle gives you experience and gold. Experience raises your level, and gold buys items in the shop.
5. If your HP drops to zero in a battle, it's **GAME OVER**.

---

## Hero Classes

| Class | HP | Attack |
|---|---|---|
| Warrior | 120 | 40 |
| Rogue | 100 | 25 |
| Mage | 90 | 20 |
| Barbarian | 110 | 30 |

Class selection is case-insensitive (`warrior` and `Warrior` both work).

---

## Main Menu

| Option | Action |
|---|---|
| 1. Explore | Random exploration: a monster or the Artifact |
| 2. View Stats | Show hero stats |
| 3. Shop | Open the shop |
| 4. Exit | Quit the game |

Stats shown: name, level, current/max HP, attack, EXP, and gold.

---

## Exploring

Each exploration picks a random event out of 4:

- **3 out of 4 (75%)**: a monster appears and a battle starts.
- **1 out of 4 (25%)**: you find the **Legendary Artifact**, win the game, and receive **100 gold**.

### Monsters

A random monster is chosen from the three below:

| Monster | HP | Attack |
|---|---|---|
| Goblin | 50 | 10 |
| Troll | 70 | 15 |
| Hydra | 90 | 20 |

---

## Battle System

- Battles are turn-based: the **hero attacks first**, then the monster, until one side reaches 0 HP.
- Damage = `attack x random factor between 0.8 and 1.2`, so every hit varies.
- **Critical hit**: 20% chance, doubles the damage and awards **20 gold** with a `CRITICAL HIT` message.
- HP of both sides is displayed after every round.
- **Win**: +50 EXP and +50 gold.
- **Lose**: `GAME OVER` and the game ends.

---

## Leveling System

- EXP needed for the next level = `current level x 100`.
- When you reach the required EXP:
  - Level increases by 1 (leftover EXP carries over).
  - Attack increases by 20.
  - HP is restored to the current max, then max HP increases by 20.
- If you have enough EXP for several levels, multiple level-ups happen in a row.

---

## Shop

| # | Item | Price |
|---|---|---|
| 1 | 50 HP | 80 gold |
| 2 | 100 HP | 120 gold |
| 3 | 120 HP | 150 gold |
| 4 | 50 EXP | 200 gold |

- Not enough gold: `Your Gold Is Not Enough`.
- After a purchase, you return to the main menu.
- Invalid option: `Invalid option!` and the shop is shown again.

---

## Gold Sources

| Source | Gold |
|---|---|
| Winning a battle | +50 |
| Critical hit | +20 |
| Finding the Legendary Artifact | +100 |

---

## Win / Lose Conditions

- **Win**: find the Legendary Artifact while exploring.
- **Lose**: hero HP reaches 0 or below in a battle.
- **Quit**: choose `4. Exit` from the main menu.

---

## Handled Cases (Test Cases)

| Case | Behavior |
|---|---|
| Invalid class (e.g. `ninja`) | `Invalid class! Please try again.` and asks again |
| Class typed in different letter case | Accepted |
| Invalid menu number (e.g. `9`) | `Invalid option!` |
| Text, empty line, or decimal instead of an integer | `Invalid option!` without crashing |
| Invalid number or text in the shop | `Invalid option!` |
| Buying with insufficient gold | `Your Gold Is Not Enough` |
| Buying every shop item (1 to 4) with enough gold | Gold deducted and HP/EXP added correctly |
| Winning a battle | +50 EXP and +50 gold |
| Critical hit | Double damage and +20 gold |
| EXP reaches the required amount | Level up |
| EXP enough for multiple levels | Repeated level-ups |
| Hero dies | `GAME OVER` and the game ends |
| Finding the Artifact | Victory message, +100 gold, game ends |
| Choosing Exit | `Thanks for playing!` and the game ends |

---

## Feature Summary

- 4 hero classes with different stats.
- 3 monster types with different HP and attack.
- Turn-based battles with random damage and critical hits.
- EXP and level system that boosts attack and HP.
- Shop to buy HP and EXP with gold.
- Input validation so bad input doesn't crash the game.
- Everything in a single Java file.

## Author
Berskam Nasser, designed and built this project on my own as a [university project / personal project]
