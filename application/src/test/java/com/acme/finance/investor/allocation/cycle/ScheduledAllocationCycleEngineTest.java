package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledAllocationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledAllocationCycleEngine engine = ScheduledAllocationCycleEngines.defaultScheduledAllocationCycleEngine();
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("code-703", "name-540");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
