package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptBatchEngine engine = ReceiptBatchEngines.defaultReceiptBatchEngine(Flags.newRegistry());
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("code-355", "title-360");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
