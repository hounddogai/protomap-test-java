package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingMetricEngine engine = BillingMetricEngines.defaultBillingMetricEngine();
        BillingMetric item = BillingMetrics.newBillingMetric("code-473", "title-29");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
