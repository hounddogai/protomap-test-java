package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationCheckpointEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationCheckpointEngine engine = AllocationCheckpointEngines.defaultAllocationCheckpointEngine(Flags.newRegistry());
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("code-193", "title-587");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
