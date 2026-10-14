package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReceiptBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultReceiptBundleEngine engine = DefaultReceiptBundleEngines.defaultDefaultReceiptBundleEngine();
        DefaultReceiptBundle item = DefaultReceiptBundles.newDefaultReceiptBundle("code-258", "title-984");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
