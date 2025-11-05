public class DeckResponse {
    private boolean success;
    private String deck_id;
    private int remaining;
    private boolean shuffled;
    
    public DeckResponse(boolean success, String deck_id, int remaining, boolean shuffled) {
        this.success = success;
        this.deck_id = deck_id;
        this.remaining = remaining;
        this.shuffled = shuffled;
    }

    /**
     * @return boolean return the success
     */
    public boolean isSuccess() {
        return success;
    }

    /**
     * @param success the success to set
     */
    public void setSuccess(boolean success) {
        this.success = success;
    }

    /**
     * @return String return the deck_id
     */
    public String getDeck_id() {
        return deck_id;
    }

    /**
     * @param deck_id the deck_id to set
     */
    public void setDeck_id(String deck_id) {
        this.deck_id = deck_id;
    }

    /**
     * @return int return the remaining
     */
    public int getRemaining() {
        return remaining;
    }

    /**
     * @param remaining the remaining to set
     */
    public void setRemaining(int remaining) {
        this.remaining = remaining;
    }

    /**
     * @return boolean return the shuffled
     */
    public boolean isShuffled() {
        return shuffled;
    }

    /**
     * @param shuffled the shuffled to set
     */
    public void setShuffled(boolean shuffled) {
        this.shuffled = shuffled;
    }

    @Override
    public String toString() {
        return "DeckResponse{" +
                "success=" + success +
                ", deck_id='" + deck_id + '\'' +
                ", shuffled=" + shuffled +
                ", remaining=" + remaining +
                '}';
    }

}
