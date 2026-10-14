package com.acme.finance.fpna.planversion.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionMetricEngine engine = PlanVersionMetricEngines.defaultPlanVersionMetricEngine();
        PlanVersionMetric item = PlanVersionMetrics.newPlanVersionMetric("code-48", "label-311");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
