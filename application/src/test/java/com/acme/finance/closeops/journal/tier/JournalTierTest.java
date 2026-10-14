package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalTierTest {
    @Test
    void startsInRequested() {
        JournalTier item = JournalTiers.newJournalTier("code-96", "title-667");
        assertEquals(JournalTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        JournalTier item = JournalTiers.newJournalTier("code-96", "title-667");
        try {
            item.moveTo(JournalTierStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalTierStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        JournalTier item = JournalTiers.newJournalTier("code-96", "title-667");
        item.setStatus(JournalTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalTierStatus.REQUESTED), "move");
    }
}
