package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCreditLineAssignmentTest {
    @Test
    void startsInNew() {
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("code-203", "title-28");
        assertEquals(WeightedCreditLineAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("code-203", "title-28");
        try {
            item.moveTo(WeightedCreditLineAssignmentStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedCreditLineAssignmentStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("code-203", "title-28");
        item.setStatus(WeightedCreditLineAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedCreditLineAssignmentStatus.NEW), "move");
    }
}
