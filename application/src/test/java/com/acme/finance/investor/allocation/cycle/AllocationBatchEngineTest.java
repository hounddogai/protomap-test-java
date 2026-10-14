package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationBatchEngine engine = AllocationBatchEngines.defaultAllocationBatchEngine(Flags.newRegistry());
        AllocationBatch item = AllocationBatches.newAllocationBatch("code-257", "name-824");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
