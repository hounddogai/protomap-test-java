package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCreditLineAssignmentTest {
    @Test
    void startsInPlanned() {
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("code-944", "name-396");
        assertEquals(TieredCreditLineAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("code-944", "name-396");
        try {
            item.moveTo(TieredCreditLineAssignmentStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredCreditLineAssignmentStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("code-944", "name-396");
        item.setStatus(TieredCreditLineAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredCreditLineAssignmentStatus.PLANNED), "move");
    }
}
