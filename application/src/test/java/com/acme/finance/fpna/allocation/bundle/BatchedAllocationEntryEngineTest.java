package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedAllocationEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedAllocationEntryEngine engine = BatchedAllocationEntryEngines.defaultBatchedAllocationEntryEngine();
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("code-937", "title-173");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
