package mage.deck;

import java.util.*;
import java.util.Map.Entry;

import mage.cards.Card;
import mage.cards.ExpansionSet;
import mage.cards.Sets;
import mage.cards.decks.Constructed;
import mage.cards.decks.Deck;
import mage.cards.decks.DeckValidator;
import mage.cards.decks.DeckValidatorErrorType;

/**
 * @author thebear132
 */
public class WorldShaper extends DeckValidator {

    public WorldShaper() {
        super("WorldShaper", null);
    }
    @Override
    public int getDeckMinSize() { return 60; }

    @Override
    public int getSideboardMinSize() { return 0; }

        
    @Override
    public boolean validate(Deck deck) {
        boolean valid = true;
        errorsList.clear();
        //20091005 - 100.2a
        if (deck.getMaindeckCards().size() < getDeckMinSize()) {
            addError(DeckValidatorErrorType.DECK_SIZE, "Deck", "Must contain at least " + getDeckMinSize() + " cards: has only " + deck.getMaindeckCards().size() + " cards");
            valid = false;
        }
        //20130713 - 100.4a
        if (deck.getSideboard().size() > 15) {
            addError(DeckValidatorErrorType.DECK_SIZE, "Sideboard", "Must contain no more than 15 cards : has " + deck.getSideboard().size() + " cards");
            valid = false;
        }

        Map<String, Integer> counts = new HashMap<>();
        countCards(counts, deck.getCards());
        countCards(counts, deck.getSideboard());
        valid = checkCounts(4, counts) && valid;

        // for (String bannedCard : banned) {
        //     if (counts.containsKey(bannedCard)) {
        //         addError(DeckValidatorErrorType.BANNED, bannedCard, "Banned", true);
        //         valid = false;
        //     }
        // }

        // for (String restrictedCard : restricted) {
        //     if (counts.containsKey(restrictedCard)) {
        //         int count = counts.get(restrictedCard);
        //         if (count > 1) {
        //             addError(DeckValidatorErrorType.OTHER, restrictedCard, "Restricted amount: " + count, true);
        //             valid = false;
        //         }
        //     }
        // }

        // if (!rarities.isEmpty()) {
        //     for (Card card : deck.getCards()) {
        //         if (!rarities.contains(card.getRarity())) {
        //             if (!legalRarity(card)) {
        //                 valid = false;
        //             }
        //         }
        //     }
        //     for (Card card : deck.getSideboard()) {
        //         if (!rarities.contains(card.getRarity())) {
        //             if (!legalRarity(card)) {
        //                 valid = false;
        //             }
        //         }
        //     }
        // }

        // for (Card card : deck.getCards()) {
        //     if (!isSetAllowed(card.getExpansionSetCode())) {
        //         if (!legalSets(card)) {
        //             valid = false;
        //         }
        //     }
        // }
        // for (Card card : deck.getSideboard()) {
        //     if (!isSetAllowed(card.getExpansionSetCode())) {
        //         if (!legalSets(card)) {
        //             valid = false;
        //         }
        //     }
        // }
        return valid;
    }

    private boolean checkCounts(int maxCopies, Map<String, Integer> counts) {
        boolean valid = true;
        for (Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > getMaxCopies(entry.getKey(), maxCopies)) {
                addError(DeckValidatorErrorType.OTHER, entry.getKey(), "Too many: " + entry.getValue(), true);
                valid = false;
            }
        }
        return valid;
    }
}
