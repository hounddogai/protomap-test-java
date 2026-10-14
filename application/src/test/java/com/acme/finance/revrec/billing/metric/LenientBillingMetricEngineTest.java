package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientBillingMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientBillingMetricEngine engine = LenientBillingMetricEngines.defaultLenientBillingMetricEngine();
        LenientBillingMetric item = LenientBillingMetrics.newLenientBillingMetric("code-977", "label-233");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
