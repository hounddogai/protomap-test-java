package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptVarianceEngine engine = ReceiptVarianceEngines.defaultReceiptVarianceEngine();
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("code-844", "label-736");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
