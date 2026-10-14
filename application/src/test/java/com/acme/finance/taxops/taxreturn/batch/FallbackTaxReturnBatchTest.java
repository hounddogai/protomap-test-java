package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTaxReturnBatchTest {
    @Test
    void startsInNew() {
        FallbackTaxReturnBatch item = FallbackTaxReturnBatches.newFallbackTaxReturnBatch("code-404", "title-600");
        assertEquals(FallbackTaxReturnBatchStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        FallbackTaxReturnBatch item = FallbackTaxReturnBatches.newFallbackTaxReturnBatch("code-404", "title-600");
        try {
            item.moveTo(FallbackTaxReturnBatchStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackTaxReturnBatchStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackTaxReturnBatch item = FallbackTaxReturnBatches.newFallbackTaxReturnBatch("code-404", "title-600");
        item.setStatus(FallbackTaxReturnBatchStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackTaxReturnBatchStatus.NEW), "move");
    }
}
