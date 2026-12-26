package org.mage.test.serverside.deck;

import mage.deck.WorldShaper;

import org.junit.Test;
import org.mage.test.serverside.base.MageTestPlayerBase;

/**
 * @author thebear132
 */
public class WorldShaperDeckValidationTest extends MageTestPlayerBase {

    @Test
    public void testWorldShaper() {
        // Grist, the Hunger Tide can be your commander as its first ability applies during deck construction.
        DeckTester deckTester = new DeckTester(new WorldShaper());
        deckTester.addMaindeck("Forest", 60);
        deckTester.addMaindeck("Siege Rhino", 4);

        deckTester.validate("Should be valid Tarkir deck");
    }

    // @Test(expected = AssertionError.class)
    // public void testInvalidWorldShaper() {
    // }
}
