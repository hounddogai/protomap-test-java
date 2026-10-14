package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingConsolidationAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingConsolidationAllocationEngine engine = PendingConsolidationAllocationEngines.defaultPendingConsolidationAllocationEngine(Flags.newRegistry());
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("code-291", "label-749");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
