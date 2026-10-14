package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPreferenceTest {
    @Test
    void startsInOpen() {
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("code-869", "name-848");
        assertEquals(StrictTaxReturnPreferenceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("code-869", "name-848");
        try {
            item.moveTo(StrictTaxReturnPreferenceStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictTaxReturnPreferenceStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictTaxReturnPreference item = StrictTaxReturnPreferences.newStrictTaxReturnPreference("code-869", "name-848");
        item.setStatus(StrictTaxReturnPreferenceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictTaxReturnPreferenceStatus.OPEN), "move");
    }
}
