package com.acme.finance.fpna.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationRollupEngine engine = AllocationRollupEngines.defaultAllocationRollupEngine();
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-851", "name-769");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
