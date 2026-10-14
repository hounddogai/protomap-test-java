package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingRightOfUseAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingRightOfUseAllocationEngine engine = PendingRightOfUseAllocationEngines.defaultPendingRightOfUseAllocationEngine(Flags.newRegistry());
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("code-549", "title-35");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
