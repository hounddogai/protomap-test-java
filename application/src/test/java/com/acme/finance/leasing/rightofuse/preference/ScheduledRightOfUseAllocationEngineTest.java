package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRightOfUseAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledRightOfUseAllocationEngine engine = ScheduledRightOfUseAllocationEngines.defaultScheduledRightOfUseAllocationEngine();
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("code-870", "title-105");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
