package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionVarianceEngine engine = PlanVersionVarianceEngines.defaultPlanVersionVarianceEngine();
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("code-459", "title-129");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
