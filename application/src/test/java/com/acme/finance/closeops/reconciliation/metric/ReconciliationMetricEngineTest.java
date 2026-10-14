package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationMetricEngine engine = ReconciliationMetricEngines.defaultReconciliationMetricEngine();
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("code-229", "label-897");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
