# 🎴 Deck of Cards CLI – Java Project

A simple command-line project written in **Java**, which interacts with the public [Deck of Cards API](https://www.deckofcardsapi.com) to create, draw, and sort cards.

The project demonstrates working with:
- HTTP requests using `HttpClient`
- JSON parsing using **Gson**
- Basic object-oriented structure (`DeckResponse`, `CardResponse`)
- Sorting logic for custom objects (`Card`)
- Clean code with helper functions and simple structure

---

## 🧠 Project Flow

1. **Create a new shuffled deck**
   - Sends a GET request to the API endpoint:  
     `https://deckofcardsapi.com/api/deck/new/shuffle/?deck_count=1`
   - Parses the response into a `DeckResponse` object.

2. **Draw 15 cards from the deck**
   - Sends a request to:  
     `https://deckofcardsapi.com/api/deck/{deck_id}/draw/?count=15`
   - The response is converted into a `CardResponse` object containing a list of drawn cards.

3. **Print the drawn cards**
   - Prints all card codes (e.g., `5H KH 7C 5S 8C ...`).

4. **Sort the cards**
   - Cards are sorted first by **value** (`ACE` → `KING`),  
     and then by **suit** (`HEARTS`, `DIAMONDS`, `CLUBS`, `SPADES`).
   - The result is printed to the console.

---

## ⚙️ Requirements

- Java 11 or higher
- Gson library (`gson-2.13.2.jar`)

You can download Gson from Maven:
```bash
curl -L -o lib/gson.jar https://repo1.maven.org/maven2/com/google/code/gson/gson/2.13.2/gson-2.13.2.jar
