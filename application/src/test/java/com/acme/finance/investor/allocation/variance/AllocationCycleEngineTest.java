package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationCycleEngine engine = AllocationCycleEngines.defaultAllocationCycleEngine(Flags.newRegistry());
        AllocationCycle item = AllocationCycles.newAllocationCycle("code-937", "title-156");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
