package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPreferenceTest {
    @Test
    void startsInProposed() {
        FilingPreference item = FilingPreferences.newFilingPreference("code-659", "label-421");
        assertEquals(FilingPreferenceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        FilingPreference item = FilingPreferences.newFilingPreference("code-659", "label-421");
        try {
            item.moveTo(FilingPreferenceStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingPreferenceStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingPreference item = FilingPreferences.newFilingPreference("code-659", "label-421");
        item.setStatus(FilingPreferenceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingPreferenceStatus.PROPOSED), "move");
    }
}
