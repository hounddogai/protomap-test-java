package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptCheckpointEngine engine = ReceiptCheckpointEngines.defaultReceiptCheckpointEngine(Flags.newRegistry());
        ReceiptCheckpoint item = ReceiptCheckpoints.newReceiptCheckpoint("code-124", "title-859");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
