package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalPreferenceTest {
    @Test
    void startsInNew() {
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("code-561", "name-60");
        assertEquals(WeightedJournalPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("code-561", "name-60");
        try {
            item.moveTo(WeightedJournalPreferenceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedJournalPreferenceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("code-561", "name-60");
        item.setStatus(WeightedJournalPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedJournalPreferenceStatus.NEW), "move");
    }
}
