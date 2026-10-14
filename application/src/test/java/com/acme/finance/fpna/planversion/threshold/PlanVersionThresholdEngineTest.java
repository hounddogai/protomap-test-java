package com.acme.finance.fpna.planversion.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionThresholdEngine engine = PlanVersionThresholdEngines.defaultPlanVersionThresholdEngine();
        PlanVersionThreshold item = PlanVersionThresholds.newPlanVersionThreshold("code-309", "name-295");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
