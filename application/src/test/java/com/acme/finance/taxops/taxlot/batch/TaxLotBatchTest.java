package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotBatchTest {
    @Test
    void startsInIdle() {
        TaxLotBatch item = TaxLotBatches.newTaxLotBatch("code-59", "name-461");
        assertEquals(TaxLotBatchStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        TaxLotBatch item = TaxLotBatches.newTaxLotBatch("code-59", "name-461");
        try {
            item.moveTo(TaxLotBatchStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotBatchStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        TaxLotBatch item = TaxLotBatches.newTaxLotBatch("code-59", "name-461");
        item.setStatus(TaxLotBatchStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotBatchStatus.IDLE), "move");
    }
}
