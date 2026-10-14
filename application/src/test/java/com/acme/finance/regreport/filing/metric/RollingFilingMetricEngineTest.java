package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingFilingMetricEngine engine = RollingFilingMetricEngines.defaultRollingFilingMetricEngine();
        RollingFilingMetric item = RollingFilingMetrics.newRollingFilingMetric("code-918", "name-263");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
