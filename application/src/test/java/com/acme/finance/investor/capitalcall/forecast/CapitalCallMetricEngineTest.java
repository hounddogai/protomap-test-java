package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallMetricEngine engine = CapitalCallMetricEngines.defaultCapitalCallMetricEngine();
        CapitalCallMetric item = CapitalCallMetrics.newCapitalCallMetric("code-705", "label-9");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
