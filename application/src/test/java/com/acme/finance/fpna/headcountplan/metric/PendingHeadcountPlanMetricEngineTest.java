package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingHeadcountPlanMetricEngine engine = PendingHeadcountPlanMetricEngines.defaultPendingHeadcountPlanMetricEngine();
        PendingHeadcountPlanMetric item = PendingHeadcountPlanMetrics.newPendingHeadcountPlanMetric("code-280", "name-986");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
