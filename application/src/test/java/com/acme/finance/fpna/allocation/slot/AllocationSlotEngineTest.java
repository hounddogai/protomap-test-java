package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationSlotEngine engine = AllocationSlotEngines.defaultAllocationSlotEngine();
        AllocationSlot item = AllocationSlots.newAllocationSlot("code-7", "name-686");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
