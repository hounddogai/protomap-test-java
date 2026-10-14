package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAccrualRuleTest {
    @Test
    void startsInPlanned() {
        BatchedAccrualRule item = BatchedAccrualRules.newBatchedAccrualRule("code-856", "name-445");
        assertEquals(BatchedAccrualRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        BatchedAccrualRule item = BatchedAccrualRules.newBatchedAccrualRule("code-856", "name-445");
        try {
            item.moveTo(BatchedAccrualRuleStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedAccrualRuleStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedAccrualRule item = BatchedAccrualRules.newBatchedAccrualRule("code-856", "name-445");
        item.setStatus(BatchedAccrualRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedAccrualRuleStatus.PLANNED), "move");
    }
}
