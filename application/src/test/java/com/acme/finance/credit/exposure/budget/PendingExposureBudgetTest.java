package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingExposureBudgetTest {
    @Test
    void startsInDraft() {
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("code-241", "title-558");
        assertEquals(PendingExposureBudgetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("code-241", "title-558");
        try {
            item.moveTo(PendingExposureBudgetStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingExposureBudgetStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("code-241", "title-558");
        item.setStatus(PendingExposureBudgetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingExposureBudgetStatus.DRAFT), "move");
    }
}
