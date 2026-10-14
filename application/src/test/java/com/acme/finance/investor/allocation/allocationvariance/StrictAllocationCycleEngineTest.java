package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictAllocationCycleEngine engine = StrictAllocationCycleEngines.defaultStrictAllocationCycleEngine();
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("code-401", "label-613");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
