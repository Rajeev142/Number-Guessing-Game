# Number Guessing Game

A GUI-based Number Guessing Game developed using **Java and AWT (Abstract Window Toolkit)**.

The application challenges players to guess a randomly generated number within a user-defined range and a limited number of attempts. It provides interactive hints, special lifelines, and instant feedback to make the gameplay more engaging.

## Project Overview

The Number Guessing Game is a desktop application that combines Java programming concepts with graphical user interface development.

Players can choose their own lower and upper bounds, after which the system randomly generates a secret number within the selected range.

The objective is to identify the correct number before running out of attempts. The game also provides helpful hints and a 50-50 lifeline to assist players during gameplay.

## Features

- **Interactive GUI:** Desktop interface developed using Java AWT.
- **Custom Number Range:** Players can define their own lower and upper bounds.
- **Random Number Generation:** Generates a random number within the selected range.
- **Limited Attempts:** Automatically determines the number of attempts based on the selected range.
- **Instant Feedback:** Indicates whether the guessed number is too high or too low.
- **50-50 Lifeline:** Provides two possible answers, including the correct number.
- **Hint Lifeline:** Gives a clue indicating whether the secret number is above or below the midpoint of the range.
- **Game Over Dialog:** Displays the game result and reveals the secret number.
- **Restart Functionality:** Allows players to start a new game with a different range.
- **Input Validation:** Handles invalid numerical inputs and incorrect range selections.

## Game Rules

1. Enter the lower and upper bounds.
2. Click the **Start Game** button.
3. The system generates a random number within the selected range.
4. Guess the secret number using the available attempts.
5. The application provides feedback after every valid guess.
6. Use the available lifelines when needed.
7. Guess correctly before exhausting all attempts to win.

## Attempt System

The number of attempts is automatically determined by the selected range.

| Range Difference | Available Attempts |
|---|---:|
| Greater than 60 | 10 |
| Greater than 50 | 8 |
| Greater than 40 | 6 |
| 40 or less | 4 |

## Lifelines

**1. 50-50 Lifeline**

Provides two possible answers, one of which is the correct secret number.

**2. Hint Lifeline**

Provides a clue based on the midpoint of the selected range, indicating whether the secret number is greater than or less than the midpoint.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Java AWT | Graphical user interface |
| AWT Event Handling | Handling button clicks and user interactions |
| Java Math Class | Random number generation |
| Exception Handling | Managing invalid inputs |

## Installation & Setup

Follow these steps to run the application locally.

### 1. Clone the Repository

```bash
git clone https://github.com/Rajeev142/Number-Guessing-Game.git
```

### 2. Navigate to the Project Directory

```bash
cd Number-Guessing-Game
```

### 3. Compile the Java Program

```bash
javac NumberGuessingGameAWT.java
```

### 4. Run the Application

```bash
java NumberGuessingGameAWT
```

The game window will open, and you can start playing.

## Concepts Implemented

This project demonstrates practical implementation of the following Java concepts:

- Object-Oriented Programming (OOP).
- Java AWT components and containers.
- Event handling using `ActionListener`.
- Random number generation using `Math.random()`.
- Conditional statements and loops.
- Exception handling using `try-catch`.
- Inner classes and event listeners.
- GUI-based application development.

## Future Enhancements

- Add a difficulty selection feature.
- Introduce a scoring and leaderboard system.
- Add sound effects for correct and incorrect guesses.
- Improve the graphical interface.
- Track previous guesses.
- Add a timer-based challenge mode.
- Implement multiple difficulty levels.

## Author

**Rajeev Kumar**

B.Tech – Computer Science and Engineering  
GIFT Autonomous, Bhubaneswar

---

**A simple Java project that combines logical thinking, problem-solving, and GUI development into an interactive gaming experience.**
