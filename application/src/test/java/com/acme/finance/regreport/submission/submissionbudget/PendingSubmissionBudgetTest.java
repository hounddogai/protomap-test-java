package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingSubmissionBudgetTest {
    @Test
    void startsInCreated() {
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("code-154", "label-749");
        assertEquals(PendingSubmissionBudgetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("code-154", "label-749");
        try {
            item.moveTo(PendingSubmissionBudgetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingSubmissionBudgetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("code-154", "label-749");
        item.setStatus(PendingSubmissionBudgetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingSubmissionBudgetStatus.CREATED), "move");
    }
}
