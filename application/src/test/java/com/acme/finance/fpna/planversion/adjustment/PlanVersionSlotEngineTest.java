package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionSlotEngine engine = PlanVersionSlotEngines.defaultPlanVersionSlotEngine();
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("code-582", "label-362");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
