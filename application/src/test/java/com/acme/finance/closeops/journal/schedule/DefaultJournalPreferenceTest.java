package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultJournalPreferenceTest {
    @Test
    void startsInProposed() {
        DefaultJournalPreference item = DefaultJournalPreferences.newDefaultJournalPreference("code-705", "title-173");
        assertEquals(DefaultJournalPreferenceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        DefaultJournalPreference item = DefaultJournalPreferences.newDefaultJournalPreference("code-705", "title-173");
        try {
            item.moveTo(DefaultJournalPreferenceStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultJournalPreferenceStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DefaultJournalPreference item = DefaultJournalPreferences.newDefaultJournalPreference("code-705", "title-173");
        item.setStatus(DefaultJournalPreferenceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultJournalPreferenceStatus.PROPOSED), "move");
    }
}
