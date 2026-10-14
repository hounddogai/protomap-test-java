package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAssignmentTest {
    @Test
    void startsInProposed() {
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("code-158", "label-912");
        assertEquals(CashPositionAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("code-158", "label-912");
        try {
            item.moveTo(CashPositionAssignmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionAssignmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("code-158", "label-912");
        item.setStatus(CashPositionAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionAssignmentStatus.PROPOSED), "move");
    }
}
