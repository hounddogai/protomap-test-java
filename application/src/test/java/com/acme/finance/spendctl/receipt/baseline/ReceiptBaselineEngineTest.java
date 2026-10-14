package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptBaselineEngine engine = ReceiptBaselineEngines.defaultReceiptBaselineEngine(Flags.newRegistry());
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("code-255", "label-723");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
