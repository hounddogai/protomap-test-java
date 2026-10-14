package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSweepAssignmentTest {
    @Test
    void startsInProposed() {
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("code-203", "title-732");
        assertEquals(GlobalSweepAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("code-203", "title-732");
        try {
            item.moveTo(GlobalSweepAssignmentStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalSweepAssignmentStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("code-203", "title-732");
        item.setStatus(GlobalSweepAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalSweepAssignmentStatus.PROPOSED), "move");
    }
}
