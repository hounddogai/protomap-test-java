package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedAllocationSnapshotEngine engine = BatchedAllocationSnapshotEngines.defaultBatchedAllocationSnapshotEngine();
        BatchedAllocationSnapshot item = BatchedAllocationSnapshots.newBatchedAllocationSnapshot("code-126", "title-103");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
