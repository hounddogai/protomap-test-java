package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPurchaseCardMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalPurchaseCardMetricEngine engine = GlobalPurchaseCardMetricEngines.defaultGlobalPurchaseCardMetricEngine();
        GlobalPurchaseCardMetric item = GlobalPurchaseCardMetrics.newGlobalPurchaseCardMetric("code-472", "label-916");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
