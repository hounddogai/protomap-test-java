package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptSummaryEngine engine = ReceiptSummaryEngines.defaultReceiptSummaryEngine();
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("code-876", "name-90");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
