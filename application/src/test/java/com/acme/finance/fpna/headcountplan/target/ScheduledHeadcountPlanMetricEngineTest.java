package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledHeadcountPlanMetricEngine engine = ScheduledHeadcountPlanMetricEngines.defaultScheduledHeadcountPlanMetricEngine();
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("code-683", "name-523");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
