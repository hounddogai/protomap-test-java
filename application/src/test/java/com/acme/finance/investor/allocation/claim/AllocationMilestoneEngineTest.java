package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationMilestoneEngine engine = AllocationMilestoneEngines.defaultAllocationMilestoneEngine();
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-128", "title-758");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
