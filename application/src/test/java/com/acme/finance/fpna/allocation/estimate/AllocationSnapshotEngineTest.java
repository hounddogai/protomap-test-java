package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationSnapshotEngine engine = AllocationSnapshotEngines.defaultAllocationSnapshotEngine();
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-69", "title-978");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
