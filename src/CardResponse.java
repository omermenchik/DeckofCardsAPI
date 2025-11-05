import java.util.List;

public class CardResponse {

    // מחלקה פנימית מייצגת קלף אחד
    public static class Card {
        private String code;
        private String image;
        private String value;
        private String suit;

        // חובה: בנאי ריק (Gson משתמש בו בזמן הדה-סיריאליזציה)
        public Card() {}

        public Card(String code, String image, String value, String suit) {
            this.code = code;
            this.image = image;
            this.value = value;
            this.suit = suit;
        }

        public String getCode() {
            return code;
        }

        public String getImage() {
            return image;
        }

        public String getValue() {
            return value;
        }

        public String getSuit() {
            return suit;
        }

        @Override
        public String toString() {
            return code;
        }
    }

    // שדות מה־JSON
    private boolean success;
    private String deck_id;
    private List<Card> cards;
    private int remaining;

    // חובה: בנאי ריק ל-Gson
    public CardResponse() {}

    public CardResponse(boolean success, String deck_id, List<Card> cards, int remaining) {
        this.success = success;
        this.deck_id = deck_id;
        this.cards = cards;
        this.remaining = remaining;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getDeck_id() {
        return deck_id;
    }

    public List<Card> getCards() {
        return cards;
    }

    public int getRemaining() {
        return remaining;
    }

    @Override
    public String toString() {
        return "CardResponse{" +
                "success=" + success +
                ", deck_id='" + deck_id + '\'' +
                ", remaining=" + remaining +
                ", cards=" + cards +
                '}';
    }
}
    