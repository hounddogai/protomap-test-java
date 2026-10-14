package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPeriodCloseClaimTest {
    @Test
    void startsInDraft() {
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("code-83", "title-333");
        assertEquals(BatchedPeriodCloseClaimStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("code-83", "title-333");
        try {
            item.moveTo(BatchedPeriodCloseClaimStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPeriodCloseClaimStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedPeriodCloseClaim item = BatchedPeriodCloseClaims.newBatchedPeriodCloseClaim("code-83", "title-333");
        item.setStatus(BatchedPeriodCloseClaimStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPeriodCloseClaimStatus.DRAFT), "move");
    }
}
