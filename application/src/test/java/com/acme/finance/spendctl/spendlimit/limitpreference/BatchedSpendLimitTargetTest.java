package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedSpendLimitTargetTest {
    @Test
    void startsInPlanned() {
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("code-389", "title-573");
        assertEquals(BatchedSpendLimitTargetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("code-389", "title-573");
        try {
            item.moveTo(BatchedSpendLimitTargetStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedSpendLimitTargetStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedSpendLimitTarget item = BatchedSpendLimitTargets.newBatchedSpendLimitTarget("code-389", "title-573");
        item.setStatus(BatchedSpendLimitTargetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedSpendLimitTargetStatus.PLANNED), "move");
    }
}
