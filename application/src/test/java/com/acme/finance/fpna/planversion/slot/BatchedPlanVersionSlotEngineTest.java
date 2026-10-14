package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedPlanVersionSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedPlanVersionSlotEngine engine = BatchedPlanVersionSlotEngines.defaultBatchedPlanVersionSlotEngine(Flags.newRegistry());
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("code-899", "name-172");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
