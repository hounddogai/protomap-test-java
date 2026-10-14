package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentAssignmentTest {
    @Test
    void startsInIdle() {
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("code-68", "label-557");
        assertEquals(CommitmentAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("code-68", "label-557");
        try {
            item.moveTo(CommitmentAssignmentStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentAssignmentStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("code-68", "label-557");
        item.setStatus(CommitmentAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentAssignmentStatus.IDLE), "move");
    }
}
