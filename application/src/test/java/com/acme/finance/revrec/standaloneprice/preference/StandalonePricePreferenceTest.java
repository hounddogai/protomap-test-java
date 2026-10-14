package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePricePreferenceTest {
    @Test
    void startsInPlanned() {
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("code-570", "name-981");
        assertEquals(StandalonePricePreferenceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("code-570", "name-981");
        try {
            item.moveTo(StandalonePricePreferenceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePricePreferenceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("code-570", "name-981");
        item.setStatus(StandalonePricePreferenceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePricePreferenceStatus.PLANNED), "move");
    }
}
