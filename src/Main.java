import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;
import com.google.gson.Gson;

public class Main {

    private static final Gson gson = new Gson();
    private static final HttpClient client = HttpClient.newHttpClient();

    public static void main(String[] args) {
        try {
            // 1️⃣ יצירת חפיסה חדשה
            DeckResponse deck = createNewDeck();
            System.out.println("Deck ID: " + deck.getDeck_id());

            // 2️⃣ שליפת 15 קלפים
            CardResponse cards = drawCards(deck.getDeck_id(), 15);
            System.out.println("Cards Drawn:");
            printCards(cards);

            // 3️⃣ מיון הקלפים
            sortCards(cards);
            System.out.println("\nSorted Cards:");
            printCards(cards);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- פונקציות עזר ---

    // מייצרת חפיסה חדשה ומחזירה את DeckResponse
    private static DeckResponse createNewDeck() throws Exception {
        String url = "https://deckofcardsapi.com/api/deck/new/shuffle/?deck_count=1";
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("Response:\n" + response.body());
        return gson.fromJson(response.body(), DeckResponse.class);
    }

    // שולפת מספר קלפים מהחפיסה לפי deck_id
    private static CardResponse drawCards(String deckId, int count) throws Exception {
        String url = "https://deckofcardsapi.com/api/deck/" + deckId + "/draw/?count=" + count;
        HttpRequest request = HttpRequest.newBuilder().uri(URI.create(url)).GET().build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return gson.fromJson(response.body(), CardResponse.class);
    }

    // מדפיסה את קודי הקלפים
    private static void printCards(CardResponse cards) {
        cards.getCards().forEach(card -> System.out.print(card.getCode() + " "));
        System.out.println();
    }

    // ממיינת את רשימת הקלפים לפי value ואז suit
    private static void sortCards(CardResponse cards) {
        List<String> valuesOrder = List.of(
                "ACE", "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "JACK", "QUEEN", "KING"
        );

        Map<String, Integer> suitsOrder = Map.of(
                "HEARTS", 1,
                "DIAMONDS", 2,
                "CLUBS", 3,
                "SPADES", 4
        );

        cards.getCards().sort((a, b) -> {
            int valueCompare = Integer.compare(
                    valuesOrder.indexOf(a.getValue()),
                    valuesOrder.indexOf(b.getValue())
            );
            if (valueCompare != 0) return valueCompare;
            return Integer.compare(
                    suitsOrder.get(a.getSuit()),
                    suitsOrder.get(b.getSuit())
            );
        });
    }
}
