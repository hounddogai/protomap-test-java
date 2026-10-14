package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentAssignmentTest {
    @Test
    void startsInIdle() {
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("code-267", "label-422");
        assertEquals(PrimaryCommitmentAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("code-267", "label-422");
        try {
            item.moveTo(PrimaryCommitmentAssignmentStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryCommitmentAssignmentStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("code-267", "label-422");
        item.setStatus(PrimaryCommitmentAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryCommitmentAssignmentStatus.IDLE), "move");
    }
}
