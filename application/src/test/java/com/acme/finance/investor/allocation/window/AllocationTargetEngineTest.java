package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationTargetEngine engine = AllocationTargetEngines.defaultAllocationTargetEngine(Flags.newRegistry());
        AllocationTarget item = AllocationTargets.newAllocationTarget("code-142", "label-171");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
