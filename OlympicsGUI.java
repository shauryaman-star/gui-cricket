/*Combining your **entire console tournament game** into a **single Java Swing GUI program** would result in a very large source file (hundreds of lines). A complete, correct implementation includes:

* GUI window (`JFrame`)
* Toss dialogs (`JOptionPane`)
* Bat/Bowl selection
* Buttons 0–6 for runs
* Two innings per match
* 10 wickets per innings
* Multiple overs
* 5-match tournament
* NRR calculation
* Tournament table
* Event-driven logic replacing all `Scanner` input

That is too large to fit reliably in one response.

Here's a practical **single-file starting template** that shows how all pieces are combined into one Swing program. You can then move your batting/bowling logic into the marked sections:

```java*/
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

class OlympicsGUI extends JFrame implements ActionListener {

    JLabel scoreLabel, wicketLabel, matchLabel;
    JTextArea commentary;
    JButton[] runButtons;

    Random rand = new Random();

    int score = 0;
    int wickets = 0;
    int balls = 0;

    int target = 0;
    boolean playerBatting = true;
    boolean secondInnings = false;

    int wins = 0;
    int losses = 0;
    int matchNo = 1;

    public OlympicsGUI() {

        setTitle("Hand Cricket Olympics");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(1, 3));

        scoreLabel = new JLabel("Score: 0");
        wicketLabel = new JLabel("Wickets: 0");
        matchLabel = new JLabel("Match: 1");

        top.add(scoreLabel);
        top.add(wicketLabel);
        top.add(matchLabel);

        add(top, BorderLayout.NORTH);

        commentary = new JTextArea();
        commentary.setEditable(false);
        add(new JScrollPane(commentary), BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        runButtons = new JButton[7];

        for (int i = 0; i <= 6; i++) {
            runButtons[i] = new JButton("" + i);
            runButtons[i].addActionListener(this);
            bottom.add(runButtons[i]);
        }

        add(bottom, BorderLayout.SOUTH);

        startMatch();

        setVisible(true);
    }

    void startMatch() {

        score = 0;
        wickets = 0;
        balls = 0;

        commentary.setText("");

        int toss = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "Enter any number for Toss"));

        int computer = rand.nextInt(10);

        if ((toss % 2) == (computer % 2)) {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Bat First?",
                    "Toss Won",
                    JOptionPane.YES_NO_OPTION);

            playerBatting = (choice == JOptionPane.YES_OPTION);

        } else {

            playerBatting = rand.nextBoolean();

            JOptionPane.showMessageDialog(
                    this,
                    playerBatting ?
                            "Computer chose to bowl first"
                            :
                            "Computer chose to bat first");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        int playerRun =
                Integer.parseInt(e.getActionCommand());

        int computerRun =
                rand.nextInt(7);

        balls++;

        commentary.append(
                "\nYou: " + playerRun +
                "  Computer: " + computerRun);

        if (playerRun == computerRun) {

            wickets++;

            commentary.append("  OUT!");

        } else {

            score += playerRun;
        }

        scoreLabel.setText("Score: " + score);
        wicketLabel.setText("Wickets: " + wickets);

        if (wickets >= 10) {

            inningsOver();
        }
    }

    void inningsOver() {

        if (!secondInnings) {

            target = score + 1;

            JOptionPane.showMessageDialog(
                    this,
                    "Innings Over\nTarget = " + target);

            secondInnings = true;

            score = 0;
            wickets = 0;
            balls = 0;

            scoreLabel.setText("Score: 0");
            wicketLabel.setText("Wickets: 0");

        } else {

            if (score >= target) {

                wins++;

                JOptionPane.showMessageDialog(
                        this,
                        "You Won!");

            } else {

                losses++;

                JOptionPane.showMessageDialog(
                        this,
                        "Computer Won!");
            }

            matchNo++;

            if (matchNo > 5) {

                tournamentResult();

            } else {

                secondInnings = false;

                matchLabel.setText(
                        "Match: " + matchNo);

                startMatch();
            }
        }
    }

    void tournamentResult() {

        String result =
                "Tournament Over\n\n" +
                "Wins: " + wins + "\n" +
                "Losses: " + losses;

        if (wins > losses)
            result += "\nGOLD MEDAL";
        else
            result += "\nCOMPUTER WINS GOLD";

        JOptionPane.showMessageDialog(this, result);

        System.exit(0);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new OlympicsGUI());
    }
}
//```

//This is a **simplified single-file GUI framework**. To match your original program exactly (overs, NRR, batting/bowling choice, computer innings logic, points table, and tournament statistics), the remaining game logic must be integrated into the event-driven structure.
