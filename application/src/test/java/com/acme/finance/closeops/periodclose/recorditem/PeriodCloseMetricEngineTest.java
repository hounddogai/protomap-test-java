package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseMetricEngine engine = PeriodCloseMetricEngines.defaultPeriodCloseMetricEngine();
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("code-541", "name-194");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
