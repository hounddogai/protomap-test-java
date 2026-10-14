package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackJournalPolicyTest {
    @Test
    void startsInPlanned() {
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("code-724", "label-518");
        assertEquals(FallbackJournalPolicyStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("code-724", "label-518");
        try {
            item.moveTo(FallbackJournalPolicyStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackJournalPolicyStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackJournalPolicy item = FallbackJournalPolicies.newFallbackJournalPolicy("code-724", "label-518");
        item.setStatus(FallbackJournalPolicyStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackJournalPolicyStatus.PLANNED), "move");
    }
}
