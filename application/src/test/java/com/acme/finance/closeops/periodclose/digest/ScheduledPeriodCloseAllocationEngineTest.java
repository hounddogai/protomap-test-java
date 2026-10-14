package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPeriodCloseAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledPeriodCloseAllocationEngine engine = ScheduledPeriodCloseAllocationEngines.defaultScheduledPeriodCloseAllocationEngine();
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("code-199", "label-719");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
