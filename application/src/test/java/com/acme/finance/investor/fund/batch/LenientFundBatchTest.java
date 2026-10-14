package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientFundBatchTest {
    @Test
    void startsInNew() {
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("code-982", "name-594");
        assertEquals(LenientFundBatchStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("code-982", "name-594");
        try {
            item.moveTo(LenientFundBatchStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientFundBatchStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("code-982", "name-594");
        item.setStatus(LenientFundBatchStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientFundBatchStatus.NEW), "move");
    }
}
