package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationAssignmentTest {
    @Test
    void startsInPlanned() {
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("code-521", "name-266");
        assertEquals(ReconciliationAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("code-521", "name-266");
        try {
            item.moveTo(ReconciliationAssignmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationAssignmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ReconciliationAssignment item = ReconciliationAssignments.newReconciliationAssignment("code-521", "name-266");
        item.setStatus(ReconciliationAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationAssignmentStatus.PLANNED), "move");
    }
}
