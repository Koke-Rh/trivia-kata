package trivia;

import java.util.ArrayList;
import java.util.LinkedList;

// REFACTOR ME
public class Game implements IGame {
   private static final int BOARD_SIZE = 12;
   ArrayList<Player> players = new ArrayList<>();
   QuestionDeck deck = new QuestionDeck();

   int currentPlayer = 0;
   boolean isGettingOutOfPenaltyBox;

   public Game() {
   }

   public boolean isPlayable() {
      return (howManyPlayers() >= 2);
   }

   public boolean add(String playerName) {
      players.add(new Player(playerName));

      System.out.println(playerName + " was added");
      System.out.println("They are player number " + players.size());
      return true;
   }

   public int howManyPlayers() {
      return players.size();
   }

   public void roll(int roll) {
      System.out.println(players.get(currentPlayer).name + " is the current player");
      System.out.println("They have rolled a " + roll);

      if (players.get(currentPlayer).inPenaltyBox) {
         if (roll % 2 != 0) {
            isGettingOutOfPenaltyBox = true;

            System.out.println(players.get(currentPlayer).name + " is getting out of the penalty box");
            players.get(currentPlayer).position = players.get(currentPlayer).position + roll;
            if (players.get(currentPlayer).position > BOARD_SIZE) players.get(currentPlayer).position = players.get(currentPlayer).position - 12;

            System.out.println(players.get(currentPlayer).name
                               + "'s new location is "
                               + players.get(currentPlayer).position);
            System.out.println("The category is " + currentCategory());
            deck.askQuestion(currentCategory());
         } else {
            System.out.println(players.get(currentPlayer).name + " is not getting out of the penalty box");
            isGettingOutOfPenaltyBox = false;
         }

      } else {

         players.get(currentPlayer).position = players.get(currentPlayer).position + roll;
         if (players.get(currentPlayer).position > 12) players.get(currentPlayer).position = players.get(currentPlayer).position - 12;

         System.out.println(players.get(currentPlayer).name
                            + "'s new location is "
                            + players.get(currentPlayer).position);
         System.out.println("The category is " + currentCategory());
         deck.askQuestion(currentCategory());
      }

   }

   private String currentCategory() {
      if (players.get(currentPlayer).position - 1 == 0) return "Pop";
      if (players.get(currentPlayer).position - 1 == 4) return "Pop";
      if (players.get(currentPlayer).position - 1 == 8) return "Pop";
      if (players.get(currentPlayer).position - 1 == 1) return "Science";
      if (players.get(currentPlayer).position - 1 == 5) return "Science";
      if (players.get(currentPlayer).position - 1 == 9) return "Science";
      if (players.get(currentPlayer).position - 1 == 2) return "Sports";
      if (players.get(currentPlayer).position - 1 == 6) return "Sports";
      if (players.get(currentPlayer).position - 1 == 10) return "Sports";
      if (players.get(currentPlayer).position - 1 == 3) return "Geography";
      if (players.get(currentPlayer).position - 1 == 7) return "Geography";
      return "Rock";
   }

   public boolean handleCorrectAnswer() {
      if (players.get(currentPlayer).inPenaltyBox) {
         if (isGettingOutOfPenaltyBox) {
            System.out.println("Answer was correct!!!!");
            players.get(currentPlayer).inPenaltyBox = false;
            players.get(currentPlayer).coins++;
            System.out.println(players.get(currentPlayer).name
                               + " now has "
                               + players.get(currentPlayer).coins
                               + " Gold Coins.");

            boolean winner = isNotAWinner();
            nextPlayer();

            return winner;
         } else {
            nextPlayer();
            return true;
         }

      } else {

         System.out.println("Answer was correct!!!!");
         players.get(currentPlayer).coins++;
         System.out.println(players.get(currentPlayer).name
                            + " now has "
                            + players.get(currentPlayer).coins
                            + " Gold Coins.");

         boolean winner = isNotAWinner();
         nextPlayer();

         return winner;
      }
   }

   public boolean wrongAnswer() {
      System.out.println("Question was incorrectly answered");
      System.out.println(players.get(currentPlayer).name + " was sent to the penalty box");
      players.get(currentPlayer).inPenaltyBox = true;

      nextPlayer();
      return true;
   }

   private void nextPlayer() {
      currentPlayer++;
      if (currentPlayer == players.size()) currentPlayer = 0;
   }

   private boolean isNotAWinner() {
      return !(players.get(currentPlayer).coins == 6);
   }
}

class Player {
    final String name;
    int position = 1;
    int coins = 0;
    boolean inPenaltyBox = false;

    Player(String name) {
        this.name = name;
    }
}

class QuestionDeck {
    private final LinkedList<String> popQuestions = new LinkedList<>();
    private final LinkedList<String> scienceQuestions = new LinkedList<>();
    private final LinkedList<String> sportsQuestions = new LinkedList<>();
    private final LinkedList<String> rockQuestions = new LinkedList<>();
    private final LinkedList<String> geographyQuestions = new LinkedList<>();

    QuestionDeck() {
        for (int i = 0; i < 50; i++) {
            popQuestions.addLast("Pop Question " + i);
            scienceQuestions.addLast(("Science Question " + i));
            sportsQuestions.addLast(("Sports Question " + i));
            rockQuestions.addLast("Rock Question " + i);
            geographyQuestions.addLast("Geography Question " + i);
        }
    }

    public void askQuestion(String category) {
        if (category.equals("Pop"))
            System.out.println(popQuestions.removeFirst());
        if (category.equals("Science"))
            System.out.println(scienceQuestions.removeFirst());
        if (category.equals("Sports"))
            System.out.println(sportsQuestions.removeFirst());
        if (category.equals("Geography"))
            System.out.println(geographyQuestions.removeFirst());
        if (category.equals("Rock"))
            System.out.println(rockQuestions.removeFirst());
    }
}