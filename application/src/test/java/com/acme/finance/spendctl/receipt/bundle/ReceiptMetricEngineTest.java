package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptMetricEngine engine = ReceiptMetricEngines.defaultReceiptMetricEngine(Flags.newRegistry());
        ReceiptMetric item = ReceiptMetrics.newReceiptMetric("code-578", "label-224");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
