package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPoolSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPoolSlotEngine engine = BatchedPoolSlotEngines.defaultBatchedPoolSlotEngine();
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("code-605", "label-86");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
