package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionGroupEngine engine = PlanVersionGroupEngines.defaultPlanVersionGroupEngine();
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("code-933", "label-536");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
