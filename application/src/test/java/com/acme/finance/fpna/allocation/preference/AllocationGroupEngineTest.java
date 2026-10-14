package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationGroupEngine engine = AllocationGroupEngines.defaultAllocationGroupEngine(Flags.newRegistry());
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-744", "title-270");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
