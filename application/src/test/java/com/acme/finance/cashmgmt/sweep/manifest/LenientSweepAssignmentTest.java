package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientSweepAssignmentTest {
    @Test
    void startsInRequested() {
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("code-223", "title-30");
        assertEquals(LenientSweepAssignmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("code-223", "title-30");
        try {
            item.moveTo(LenientSweepAssignmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientSweepAssignmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("code-223", "title-30");
        item.setStatus(LenientSweepAssignmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientSweepAssignmentStatus.REQUESTED), "move");
    }
}
