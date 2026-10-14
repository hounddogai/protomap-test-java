package com.acme.finance.closeops.journal.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedJournalAuditTest {
    @Test
    void startsInPlanned() {
        WeightedJournalAudit item = WeightedJournalAudits.newWeightedJournalAudit("code-143", "title-428");
        assertEquals(WeightedJournalAuditStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        WeightedJournalAudit item = WeightedJournalAudits.newWeightedJournalAudit("code-143", "title-428");
        try {
            item.moveTo(WeightedJournalAuditStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedJournalAuditStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WeightedJournalAudit item = WeightedJournalAudits.newWeightedJournalAudit("code-143", "title-428");
        item.setStatus(WeightedJournalAuditStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedJournalAuditStatus.PLANNED), "move");
    }
}
