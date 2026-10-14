package com.acme.finance.investor.distribution.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDistributionAssignmentTest {
    @Test
    void startsInPlanned() {
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("code-759", "name-318");
        assertEquals(StrictDistributionAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("code-759", "name-318");
        try {
            item.moveTo(StrictDistributionAssignmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictDistributionAssignmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("code-759", "name-318");
        item.setStatus(StrictDistributionAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictDistributionAssignmentStatus.PLANNED), "move");
    }
}
