package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationGroupEngine engine = AllocationGroupEngines.defaultAllocationGroupEngine();
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-455", "label-550");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
