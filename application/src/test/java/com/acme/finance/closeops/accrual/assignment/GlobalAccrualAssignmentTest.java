package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAccrualAssignmentTest {
    @Test
    void startsInOpen() {
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("code-18", "title-737");
        assertEquals(GlobalAccrualAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("code-18", "title-737");
        try {
            item.moveTo(GlobalAccrualAssignmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalAccrualAssignmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("code-18", "title-737");
        item.setStatus(GlobalAccrualAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalAccrualAssignmentStatus.OPEN), "move");
    }
}
