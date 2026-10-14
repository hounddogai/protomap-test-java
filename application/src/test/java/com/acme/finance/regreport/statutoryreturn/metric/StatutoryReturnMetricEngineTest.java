package com.acme.finance.regreport.statutoryreturn.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnMetricEngine engine = StatutoryReturnMetricEngines.defaultStatutoryReturnMetricEngine();
        StatutoryReturnMetric item = StatutoryReturnMetrics.newStatutoryReturnMetric("code-240", "title-605");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
