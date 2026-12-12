# Hangman

The classic word-guessing game in the console.

## Features

- A random word from a list of 20
- Shows the word as underscores and reveals letters as you guess them
- 6 wrong guesses allowed, with the number left shown
- Shows the letters already guessed, and doesn't punish repeating one
- Accepts only single letters
- Win or lose message, then an option to play again

## What I learned

- `char[]` arrays and `StringBuilder`
- Keeping track of game state
- Breaking a program into small methods

## How to run

Open this folder in IntelliJ IDEA (**File > Open**) and run `Hangman.java` in `src`.

Or from a terminal in this folder:

```bash
javac -d out src/*.java
java -cp out Hangman
```
