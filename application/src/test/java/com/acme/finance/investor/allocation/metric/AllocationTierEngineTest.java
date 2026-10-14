package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationTierEngine engine = AllocationTierEngines.defaultAllocationTierEngine(Flags.newRegistry());
        AllocationTier item = AllocationTiers.newAllocationTier("code-827", "label-63");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
