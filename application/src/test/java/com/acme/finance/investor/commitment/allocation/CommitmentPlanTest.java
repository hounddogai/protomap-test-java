package com.acme.finance.investor.commitment.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentPlanTest {
    @Test
    void startsInIdle() {
        CommitmentPlan item = CommitmentPlans.newCommitmentPlan("code-393", "name-34");
        assertEquals(CommitmentPlanStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        CommitmentPlan item = CommitmentPlans.newCommitmentPlan("code-393", "name-34");
        try {
            item.moveTo(CommitmentPlanStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentPlanStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CommitmentPlan item = CommitmentPlans.newCommitmentPlan("code-393", "name-34");
        item.setStatus(CommitmentPlanStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentPlanStatus.IDLE), "move");
    }
}
