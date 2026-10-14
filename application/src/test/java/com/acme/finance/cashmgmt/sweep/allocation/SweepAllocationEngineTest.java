package com.acme.finance.cashmgmt.sweep.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepAllocationEngine engine = SweepAllocationEngines.defaultSweepAllocationEngine();
        SweepAllocation item = SweepAllocations.newSweepAllocation("code-903", "title-890");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
