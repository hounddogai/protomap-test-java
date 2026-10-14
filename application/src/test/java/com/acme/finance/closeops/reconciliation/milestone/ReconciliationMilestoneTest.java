package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationMilestoneTest {
    @Test
    void startsInDraft() {
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("code-588", "label-31");
        assertEquals(ReconciliationMilestoneStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("code-588", "label-31");
        try {
            item.moveTo(ReconciliationMilestoneStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationMilestoneStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ReconciliationMilestone item = ReconciliationMilestones.newReconciliationMilestone("code-588", "label-31");
        item.setStatus(ReconciliationMilestoneStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationMilestoneStatus.DRAFT), "move");
    }
}
