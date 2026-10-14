package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientConsolidationAllocationEngine engine = LenientConsolidationAllocationEngines.defaultLenientConsolidationAllocationEngine(Flags.newRegistry());
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("code-822", "name-99");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
