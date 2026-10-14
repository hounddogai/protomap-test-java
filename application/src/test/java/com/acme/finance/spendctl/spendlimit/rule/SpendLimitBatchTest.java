package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitBatchTest {
    @Test
    void startsInOpen() {
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("code-297", "title-548");
        assertEquals(SpendLimitBatchStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("code-297", "title-548");
        try {
            item.moveTo(SpendLimitBatchStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SpendLimitBatchStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SpendLimitBatch item = SpendLimitBatches.newSpendLimitBatch("code-297", "title-548");
        item.setStatus(SpendLimitBatchStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SpendLimitBatchStatus.OPEN), "move");
    }
}
