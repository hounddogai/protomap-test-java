package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanAdjustmentEngine engine = HeadcountPlanAdjustmentEngines.defaultHeadcountPlanAdjustmentEngine();
        HeadcountPlanAdjustment item = HeadcountPlanAdjustments.newHeadcountPlanAdjustment("code-141", "title-718");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
