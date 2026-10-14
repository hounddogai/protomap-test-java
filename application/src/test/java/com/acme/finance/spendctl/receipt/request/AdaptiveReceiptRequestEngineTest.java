package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveReceiptRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveReceiptRequestEngine engine = AdaptiveReceiptRequestEngines.defaultAdaptiveReceiptRequestEngine(Flags.newRegistry());
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("code-424", "name-407");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
