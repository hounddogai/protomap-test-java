package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientJournalTierTest {
    @Test
    void startsInProposed() {
        LenientJournalTier item = LenientJournalTiers.newLenientJournalTier("code-882", "label-402");
        assertEquals(LenientJournalTierStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LenientJournalTier item = LenientJournalTiers.newLenientJournalTier("code-882", "label-402");
        try {
            item.moveTo(LenientJournalTierStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientJournalTierStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LenientJournalTier item = LenientJournalTiers.newLenientJournalTier("code-882", "label-402");
        item.setStatus(LenientJournalTierStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientJournalTierStatus.PROPOSED), "move");
    }
}
