package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredSubmissionBudgetTest {
    @Test
    void startsInNew() {
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("code-686", "name-513");
        assertEquals(TieredSubmissionBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("code-686", "name-513");
        try {
            item.moveTo(TieredSubmissionBudgetStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredSubmissionBudgetStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("code-686", "name-513");
        item.setStatus(TieredSubmissionBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredSubmissionBudgetStatus.NEW), "move");
    }
}
