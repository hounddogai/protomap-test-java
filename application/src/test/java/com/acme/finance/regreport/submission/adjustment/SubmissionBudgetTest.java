package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionBudgetTest {
    @Test
    void startsInDraft() {
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("code-8", "title-86");
        assertEquals(SubmissionBudgetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("code-8", "title-86");
        try {
            item.moveTo(SubmissionBudgetStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionBudgetStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("code-8", "title-86");
        item.setStatus(SubmissionBudgetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionBudgetStatus.DRAFT), "move");
    }
}
