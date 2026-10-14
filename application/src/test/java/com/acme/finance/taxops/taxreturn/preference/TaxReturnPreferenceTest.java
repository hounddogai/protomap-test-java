package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnPreferenceTest {
    @Test
    void startsInOpen() {
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("code-744", "title-912");
        assertEquals(TaxReturnPreferenceStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("code-744", "title-912");
        try {
            item.moveTo(TaxReturnPreferenceStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnPreferenceStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TaxReturnPreference item = TaxReturnPreferences.newTaxReturnPreference("code-744", "title-912");
        item.setStatus(TaxReturnPreferenceStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnPreferenceStatus.OPEN), "move");
    }
}
