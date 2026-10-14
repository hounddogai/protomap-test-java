package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAccrualAssignmentTest {
    @Test
    void startsInDraft() {
        PrimaryAccrualAssignment item = PrimaryAccrualAssignments.newPrimaryAccrualAssignment("code-203", "title-570");
        assertEquals(PrimaryAccrualAssignmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PrimaryAccrualAssignment item = PrimaryAccrualAssignments.newPrimaryAccrualAssignment("code-203", "title-570");
        try {
            item.moveTo(PrimaryAccrualAssignmentStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryAccrualAssignmentStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PrimaryAccrualAssignment item = PrimaryAccrualAssignments.newPrimaryAccrualAssignment("code-203", "title-570");
        item.setStatus(PrimaryAccrualAssignmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryAccrualAssignmentStatus.DRAFT), "move");
    }
}
