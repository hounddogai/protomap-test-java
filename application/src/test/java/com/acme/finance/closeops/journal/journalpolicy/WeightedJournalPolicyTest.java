package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalPolicyTest {
    @Test
    void startsInIdle() {
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("code-219", "title-703");
        assertEquals(WeightedJournalPolicyStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("code-219", "title-703");
        try {
            item.moveTo(WeightedJournalPolicyStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedJournalPolicyStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        WeightedJournalPolicy item = WeightedJournalPolicies.newWeightedJournalPolicy("code-219", "title-703");
        item.setStatus(WeightedJournalPolicyStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedJournalPolicyStatus.IDLE), "move");
    }
}
