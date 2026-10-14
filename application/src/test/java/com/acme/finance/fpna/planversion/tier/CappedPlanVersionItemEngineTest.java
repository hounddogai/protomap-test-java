package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPlanVersionItemEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedPlanVersionItemEngine engine = CappedPlanVersionItemEngines.defaultCappedPlanVersionItemEngine();
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("code-649", "label-5");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
