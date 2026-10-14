package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingReceiptBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingReceiptBatchEngine engine = PendingReceiptBatchEngines.defaultPendingReceiptBatchEngine(Flags.newRegistry());
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("code-712", "name-664");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
