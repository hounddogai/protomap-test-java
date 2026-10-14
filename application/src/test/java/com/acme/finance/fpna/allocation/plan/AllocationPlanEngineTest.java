package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationPlanEngine engine = AllocationPlanEngines.defaultAllocationPlanEngine();
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-43", "label-58");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
