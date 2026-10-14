package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalEstimateTest {
    @Test
    void startsInProposed() {
        JournalEstimate item = JournalEstimates.newJournalEstimate("code-269", "name-643");
        assertEquals(JournalEstimateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        JournalEstimate item = JournalEstimates.newJournalEstimate("code-269", "name-643");
        try {
            item.moveTo(JournalEstimateStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(JournalEstimateStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        JournalEstimate item = JournalEstimates.newJournalEstimate("code-269", "name-643");
        item.setStatus(JournalEstimateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(JournalEstimateStatus.PROPOSED), "move");
    }
}
