package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPoolAssignmentTest {
    @Test
    void startsInNew() {
        WeightedPoolAssignment item = WeightedPoolAssignments.newWeightedPoolAssignment("code-326", "name-654");
        assertEquals(WeightedPoolAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        WeightedPoolAssignment item = WeightedPoolAssignments.newWeightedPoolAssignment("code-326", "name-654");
        try {
            item.moveTo(WeightedPoolAssignmentStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPoolAssignmentStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedPoolAssignment item = WeightedPoolAssignments.newWeightedPoolAssignment("code-326", "name-654");
        item.setStatus(WeightedPoolAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPoolAssignmentStatus.NEW), "move");
    }
}
