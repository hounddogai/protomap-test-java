package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepAssignmentTest {
    @Test
    void startsInNew() {
        SweepAssignment item = SweepAssignments.newSweepAssignment("code-462", "title-814");
        assertEquals(SweepAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        SweepAssignment item = SweepAssignments.newSweepAssignment("code-462", "title-814");
        try {
            item.moveTo(SweepAssignmentStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepAssignmentStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        SweepAssignment item = SweepAssignments.newSweepAssignment("code-462", "title-814");
        item.setStatus(SweepAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepAssignmentStatus.NEW), "move");
    }
}
