import java.awt.*;
import java.awt.event.*;

class NumberGuessingGameAWT extends Frame 
{
    Label instructionLabel, resultLabel, attemptsLabel, guessLabel;
    TextField lowerBoundField, upperBoundField, guessTextField;
    Button submitButton, startButton, lifeline50Button, hintButton, restartButton;
    int numberToGuess;
    int attemptsLeft;
    int totalAttempts;
    int lowerBound, upperBound;

    NumberGuessingGameAWT() 
    {
        setTitle("Number Guessing Game");
        setSize(500, 500); 
        setLayout(null);
        setBackground(new Color(204, 255, 204));

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font buttonFont = new Font("Arial", Font.PLAIN, 16);
        Font textFieldFont = new Font("Arial", Font.PLAIN, 16);

        instructionLabel = new Label("Enter the lower and upper bounds:");
        instructionLabel.setFont(labelFont);
        instructionLabel.setForeground(new Color(51, 51, 255));
        instructionLabel.setBounds(50, 50, 250, 30);

        Label lowerBoundLabel = new Label("Lower Bound:");
        lowerBoundLabel.setFont(labelFont);
        lowerBoundLabel.setForeground(new Color(51, 51, 255));
        lowerBoundLabel.setBounds(50, 90, 100, 30);

        lowerBoundField = new TextField();
        lowerBoundField.setFont(textFieldFont);
        lowerBoundField.setBackground(new Color(255, 255, 255));
        lowerBoundField.setForeground(new Color(0, 0, 0));
        lowerBoundField.setBounds(150, 90, 50, 25);

        Label upperBoundLabel = new Label("Upper Bound:");
        upperBoundLabel.setFont(labelFont);
        upperBoundLabel.setForeground(new Color(51, 51, 255));
        upperBoundLabel.setBounds(250, 90, 100, 30);

        upperBoundField = new TextField();
        upperBoundField.setFont(textFieldFont);
        upperBoundField.setBackground(new Color(255, 255, 255));
        upperBoundField.setForeground(new Color(0, 0, 0));
        upperBoundField.setBounds(350, 90, 50, 25);

        startButton = new Button("Start Game");
        startButton.setFont(buttonFont);
        startButton.setBackground(new Color(51, 153, 255));
        startButton.setForeground(Color.WHITE);
        startButton.setBounds(170, 130, 100, 30);

        guessLabel = new Label("Enter your guess:");
        guessLabel.setFont(labelFont);
        guessLabel.setForeground(new Color(51, 51, 255));
        guessLabel.setBounds(50, 170, 180, 30);

        guessTextField = new TextField();
        guessTextField.setFont(textFieldFont);
        guessTextField.setBackground(new Color(255, 255, 255));
        guessTextField.setForeground(new Color(0, 0, 0));
        guessTextField.setBounds(230, 170, 100, 30);

        submitButton = new Button("Submit Guess");
        submitButton.setFont(buttonFont);
        submitButton.setBackground(new Color(255, 165, 0));
        submitButton.setForeground(Color.WHITE);
        submitButton.setBounds(340, 170, 120, 30);

        lifeline50Button = new Button("50-50 Lifeline");
        lifeline50Button.setFont(buttonFont);
        lifeline50Button.setBackground(new Color(255, 69, 0));
        lifeline50Button.setForeground(Color.WHITE);
        lifeline50Button.setBounds(50, 210, 120, 30);

        hintButton = new Button("Hint Lifeline");
        hintButton.setFont(buttonFont);
        hintButton.setBackground(new Color(0, 204, 102));
        hintButton.setForeground(Color.WHITE);
        hintButton.setBounds(190, 210, 120, 30);

        restartButton = new Button("Restart Game");
        restartButton.setFont(buttonFont);
        restartButton.setBackground(new Color(0, 153, 76));
        restartButton.setForeground(Color.WHITE);
        restartButton.setBounds(170, 250, 120, 30);

        resultLabel = new Label("Enter bounds and press 'Start Game'");
        resultLabel.setFont(labelFont);
        resultLabel.setForeground(new Color(255, 0, 0));
        resultLabel.setBounds(50, 300, 400, 30);

        attemptsLabel = new Label("Attempts Left: 0");
        attemptsLabel.setFont(labelFont);
        attemptsLabel.setBounds(50, 350, 150, 30);

        add(instructionLabel);
        add(lowerBoundLabel);
        add(lowerBoundField);
        add(upperBoundLabel);
        add(upperBoundField);
        add(startButton);
        add(guessLabel);
        add(guessTextField);
        add(submitButton);
        add(resultLabel);
        add(attemptsLabel);
        add(lifeline50Button);
        add(hintButton);
        add(restartButton);

        submitButton.setEnabled(false);
        lifeline50Button.setEnabled(false);
        hintButton.setEnabled(false);
        restartButton.setEnabled(false);

        startButton.addActionListener(new StartButtonListener());
        submitButton.addActionListener(new SubmitButtonListener());
        lifeline50Button.addActionListener(new Lifeline50ButtonListener());
        hintButton.addActionListener(new HintButtonListener());
        restartButton.addActionListener(new RestartButtonListener());

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    void startNewGame() {
        try {
            lowerBound = Integer.parseInt(lowerBoundField.getText());
            upperBound = Integer.parseInt(upperBoundField.getText());

            if (lowerBound >= upperBound) {
                resultLabel.setText("Lower bound must be less than upper bound.");
                return;
            }

            numberToGuess = (int) (Math.random() * (upperBound - lowerBound + 1)) + lowerBound;

            int range = upperBound - lowerBound;

            if (range > 60) {
                attemptsLeft = 10;
            } else if (range > 50) {
                attemptsLeft = 8;
            } else if (range > 40) {
                attemptsLeft = 6;
            } else {
                attemptsLeft = 4;
            }

            totalAttempts = 0;
            resultLabel.setText("Guess the number!");
            attemptsLabel.setText("Attempts Left: " + attemptsLeft);
            
            submitButton.setEnabled(true);
            lifeline50Button.setEnabled(true);
            hintButton.setEnabled(true);
            restartButton.setEnabled(true);
            lowerBoundField.setEnabled(false);
            upperBoundField.setEnabled(false);
            startButton.setEnabled(false);

        } catch (NumberFormatException e) {
            resultLabel.setText("Please enter valid numbers for bounds.");
        }
    }

    class StartButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            startNewGame();
        }
    }

    class SubmitButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            try {
                int userGuess = Integer.parseInt(guessTextField.getText());
                if (userGuess < lowerBound || userGuess > upperBound) {
                    resultLabel.setText("Guess must be between " + lowerBound + " and " + upperBound);
                    return;
                }
                totalAttempts++;
                attemptsLeft--;
                if (userGuess == numberToGuess) {
                    resultLabel.setText("Congratulations! You guessed the number in " + totalAttempts + " attempts.");
                    showGameOverDialog("Congratulations!");
                    submitButton.setEnabled(false);
                    lifeline50Button.setEnabled(false);
                    hintButton.setEnabled(false);
                } else if (userGuess < numberToGuess) {
                    resultLabel.setText("Too low! Try again.");
                } else {
                    resultLabel.setText("Too high! Try again.");
                }
                attemptsLabel.setText("Attempts Left: " + attemptsLeft);
                if (attemptsLeft == 0) {
                    resultLabel.setText("Game Over! The number was " + numberToGuess);
                    showGameOverDialog("Game Over");
                    submitButton.setEnabled(false);
                    lifeline50Button.setEnabled(false);
                    hintButton.setEnabled(false);
                }
            } catch (NumberFormatException ex) {
                resultLabel.setText("Please enter a valid number for the guess.");
            }
        }
    }

    class Lifeline50ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            int range = upperBound - lowerBound + 1;
            int incorrectGuess = numberToGuess + (Math.random() > 0.5 ? 1 : -1);
            if (incorrectGuess >= lowerBound && incorrectGuess <= upperBound) {
                resultLabel.setText("One of the two possible answers is " + numberToGuess + " or " + incorrectGuess);
            }
        }
    }

    class HintButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if (numberToGuess > (lowerBound + upperBound) / 2) {
                resultLabel.setText("Hint: The number is greater than the middle of the range.");
            } else {
                resultLabel.setText("Hint: The number is less than the middle of the range.");
            }
        }
    }

    class RestartButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            lowerBoundField.setEnabled(true);
            upperBoundField.setEnabled(true);
            startButton.setEnabled(true);
            restartButton.setEnabled(false);
            submitButton.setEnabled(false);
            lifeline50Button.setEnabled(false);
            hintButton.setEnabled(false);
            resultLabel.setText("Enter bounds and press 'Start Game'");
            attemptsLabel.setText("Attempts Left: 0");
            lowerBoundField.setText("");
            upperBoundField.setText("");
            guessTextField.setText("");
        }
    }

    void showGameOverDialog(String message) {
        Dialog gameOverDialog = new Dialog(this, "Game Over", true);
        gameOverDialog.setSize(300, 150);
        gameOverDialog.setLayout(new FlowLayout());
        gameOverDialog.add(new Label(message + "\nThe number was " + numberToGuess));
        Button closeButton = new Button("Close");
        closeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                gameOverDialog.setVisible(false);
                startNewGame();
            }
        });
        gameOverDialog.add(closeButton);
        gameOverDialog.setVisible(true);
    }

    public static void main(String[] args) {
        NumberGuessingGameAWT obj = new NumberGuessingGameAWT();
    }
}