package com.acme.finance.investor.commitment.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CommitmentBudgetTest {
    @Test
    void startsInNew() {
        CommitmentBudget item = CommitmentBudgets.newCommitmentBudget("code-854", "title-128");
        assertEquals(CommitmentBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        CommitmentBudget item = CommitmentBudgets.newCommitmentBudget("code-854", "title-128");
        try {
            item.moveTo(CommitmentBudgetStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CommitmentBudgetStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CommitmentBudget item = CommitmentBudgets.newCommitmentBudget("code-854", "title-128");
        item.setStatus(CommitmentBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CommitmentBudgetStatus.NEW), "move");
    }
}
