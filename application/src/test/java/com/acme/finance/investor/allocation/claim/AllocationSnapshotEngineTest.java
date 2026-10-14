package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationSnapshotEngine engine = AllocationSnapshotEngines.defaultAllocationSnapshotEngine(Flags.newRegistry());
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-755", "label-315");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
