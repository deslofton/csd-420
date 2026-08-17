/*
 * Name: Desarai Lofton
 * Course: CSD 420-306
 * Assignment: Module 1 - JavaFX Four Random Cards
 * Date: August 16, 2026
 *
 * Purpose:
 * This JavaFX program displays four randomly selected playing cards
 * from a deck of 52 cards. The card images are stored inside the
 * cards subdirectory. When the user clicks the Refresh Cards button,
 * four new random cards are displayed.
 *
 * The program uses a lambda expression to handle the Refresh
 * button's ActionEvent.
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LoftonFourCards extends Application {

    // Array containing the four locations where cards are displayed.
    private final ImageView[] cardViews = new ImageView[4];

    @Override
    public void start(Stage primaryStage) {

        // HBox displays the four cards horizontally.
        HBox cardBox = new HBox(15);
        cardBox.setAlignment(Pos.CENTER);

        /*
         * Create four ImageView objects.
         * Each ImageView will hold one randomly selected card.
         */
        for (int i = 0; i < cardViews.length; i++) {

            cardViews[i] = new ImageView();

            // Set a consistent size for each card.
            cardViews[i].setFitWidth(120);
            cardViews[i].setFitHeight(170);
            cardViews[i].setPreserveRatio(true);

            cardBox.getChildren().add(cardViews[i]);
        }

        // Create the Refresh button.
        Button refreshButton = new Button("Refresh Cards");

        /*
         * Lambda Expression:
         * When the button is clicked, this lambda expression
         * calls displayRandomCards() to display four new cards.
         */
        refreshButton.setOnAction(event -> displayRandomCards());

        // VBox places the cards above the Refresh button.
        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        root.getChildren().addAll(cardBox, refreshButton);

        // Display four cards when the program first starts.
        displayRandomCards();

        // Create the application window.
        Scene scene = new Scene(root, 600, 300);

        primaryStage.setTitle("Four Random Playing Cards");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /*
     * Method: displayRandomCards
     *
     * Creates a list containing the numbers 1 through 52.
     * Collections.shuffle() randomly rearranges the deck.
     * The first four numbers are selected from the shuffled
     * deck, guaranteeing four unique cards.
     */
    private void displayRandomCards() {

        List<Integer> deck = new ArrayList<>();

        // Add card numbers 1 through 52.
        for (int i = 1; i <= 52; i++) {
            deck.add(i);
        }

        // Randomly shuffle the deck.
        Collections.shuffle(deck);

        // Display the first four cards.
        for (int i = 0; i < 4; i++) {

            int cardNumber = deck.get(i);

            /*
             * Build the path to the appropriate card image.
             * Example: cards/1.png
             */
            File cardFile =
                    new File("cards/" + cardNumber + ".png");

            Image cardImage =
                    new Image(cardFile.toURI().toString());

            cardViews[i].setImage(cardImage);
        }
    }

    /*
     * Launch the JavaFX application.
     */
    public static void main(String[] args) {
        launch(args);
    }
}
