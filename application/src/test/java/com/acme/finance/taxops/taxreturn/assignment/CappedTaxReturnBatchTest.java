package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedTaxReturnBatchTest {
    @Test
    void startsInDraft() {
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("code-547", "label-658");
        assertEquals(CappedTaxReturnBatchStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("code-547", "label-658");
        try {
            item.moveTo(CappedTaxReturnBatchStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedTaxReturnBatchStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedTaxReturnBatch item = CappedTaxReturnBatches.newCappedTaxReturnBatch("code-547", "label-658");
        item.setStatus(CappedTaxReturnBatchStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedTaxReturnBatchStatus.DRAFT), "move");
    }
}
