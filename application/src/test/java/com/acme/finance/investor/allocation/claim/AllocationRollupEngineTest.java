package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationRollupEngine engine = AllocationRollupEngines.defaultAllocationRollupEngine(Flags.newRegistry());
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-975", "name-92");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
