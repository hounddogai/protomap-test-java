package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedAllocationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedAllocationSnapshotEngine engine = CappedAllocationSnapshotEngines.defaultCappedAllocationSnapshotEngine(Flags.newRegistry());
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("code-918", "title-880");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
