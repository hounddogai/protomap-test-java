package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseAssignmentTest {
    @Test
    void startsInProposed() {
        PeriodCloseAssignment item = PeriodCloseAssignments.newPeriodCloseAssignment("code-655", "label-64");
        assertEquals(PeriodCloseAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        PeriodCloseAssignment item = PeriodCloseAssignments.newPeriodCloseAssignment("code-655", "label-64");
        try {
            item.moveTo(PeriodCloseAssignmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseAssignmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PeriodCloseAssignment item = PeriodCloseAssignments.newPeriodCloseAssignment("code-655", "label-64");
        item.setStatus(PeriodCloseAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseAssignmentStatus.PROPOSED), "move");
    }
}
