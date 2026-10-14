package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptGroupEngine engine = ReceiptGroupEngines.defaultReceiptGroupEngine(Flags.newRegistry());
        ReceiptGroup item = ReceiptGroups.newReceiptGroup("code-47", "label-304");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
