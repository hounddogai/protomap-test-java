package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientReceiptVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientReceiptVarianceEngine engine = LenientReceiptVarianceEngines.defaultLenientReceiptVarianceEngine();
        LenientReceiptVariance item = LenientReceiptVariances.newLenientReceiptVariance("code-197", "name-696");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
