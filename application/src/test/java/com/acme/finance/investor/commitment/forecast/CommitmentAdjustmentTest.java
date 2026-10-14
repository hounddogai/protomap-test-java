package com.acme.finance.investor.commitment.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentAdjustmentTest {
    @Test
    void startsInIdle() {
        CommitmentAdjustment item = CommitmentAdjustments.newCommitmentAdjustment("code-314", "name-108");
        assertEquals(CommitmentAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        CommitmentAdjustment item = CommitmentAdjustments.newCommitmentAdjustment("code-314", "name-108");
        try {
            item.moveTo(CommitmentAdjustmentStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentAdjustmentStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CommitmentAdjustment item = CommitmentAdjustments.newCommitmentAdjustment("code-314", "name-108");
        item.setStatus(CommitmentAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentAdjustmentStatus.IDLE), "move");
    }
}
