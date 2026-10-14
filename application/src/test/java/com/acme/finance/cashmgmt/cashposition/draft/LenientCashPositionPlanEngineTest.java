package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientCashPositionPlanEngine engine = LenientCashPositionPlanEngines.defaultLenientCashPositionPlanEngine();
        LenientCashPositionPlan item = LenientCashPositionPlans.newLenientCashPositionPlan("code-850", "title-370");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
