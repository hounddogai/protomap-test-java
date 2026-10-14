package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentTargetTest {
    @Test
    void startsInIdle() {
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("code-718", "title-416");
        assertEquals(CommitmentTargetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("code-718", "title-416");
        try {
            item.moveTo(CommitmentTargetStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentTargetStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("code-718", "title-416");
        item.setStatus(CommitmentTargetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentTargetStatus.IDLE), "move");
    }
}
