package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPoolAssignmentTest {
    @Test
    void startsInPlanned() {
        GlobalPoolAssignment item = GlobalPoolAssignments.newGlobalPoolAssignment("code-522", "title-235");
        assertEquals(GlobalPoolAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        GlobalPoolAssignment item = GlobalPoolAssignments.newGlobalPoolAssignment("code-522", "title-235");
        try {
            item.moveTo(GlobalPoolAssignmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPoolAssignmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalPoolAssignment item = GlobalPoolAssignments.newGlobalPoolAssignment("code-522", "title-235");
        item.setStatus(GlobalPoolAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPoolAssignmentStatus.PLANNED), "move");
    }
}
