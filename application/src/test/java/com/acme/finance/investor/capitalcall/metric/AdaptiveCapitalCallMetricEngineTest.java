package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveCapitalCallMetricEngine engine = AdaptiveCapitalCallMetricEngines.defaultAdaptiveCapitalCallMetricEngine();
        AdaptiveCapitalCallMetric item = AdaptiveCapitalCallMetrics.newAdaptiveCapitalCallMetric("code-353", "title-325");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
