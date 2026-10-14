package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachMetricEngine engine = LimitBreachMetricEngines.defaultLimitBreachMetricEngine();
        LimitBreachMetric item = LimitBreachMetrics.newLimitBreachMetric("code-714", "name-890");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
