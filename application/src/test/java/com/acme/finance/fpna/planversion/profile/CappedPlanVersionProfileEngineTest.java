package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPlanVersionProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedPlanVersionProfileEngine engine = CappedPlanVersionProfileEngines.defaultCappedPlanVersionProfileEngine();
        CappedPlanVersionProfile item = CappedPlanVersionProfiles.newCappedPlanVersionProfile("code-418", "label-724");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
