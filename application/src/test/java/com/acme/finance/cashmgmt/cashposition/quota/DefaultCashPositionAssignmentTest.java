package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCashPositionAssignmentTest {
    @Test
    void startsInOpen() {
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("code-394", "label-276");
        assertEquals(DefaultCashPositionAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("code-394", "label-276");
        try {
            item.moveTo(DefaultCashPositionAssignmentStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultCashPositionAssignmentStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("code-394", "label-276");
        item.setStatus(DefaultCashPositionAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultCashPositionAssignmentStatus.OPEN), "move");
    }
}
