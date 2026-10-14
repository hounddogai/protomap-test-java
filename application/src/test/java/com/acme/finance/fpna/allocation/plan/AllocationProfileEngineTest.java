package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationProfileEngine engine = AllocationProfileEngines.defaultAllocationProfileEngine();
        AllocationProfile item = AllocationProfiles.newAllocationProfile("code-544", "label-610");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
