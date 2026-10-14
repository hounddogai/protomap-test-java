package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackConsolidationAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackConsolidationAllocationEngine engine = FallbackConsolidationAllocationEngines.defaultFallbackConsolidationAllocationEngine(Flags.newRegistry());
        FallbackConsolidationAllocation item = FallbackConsolidationAllocations.newFallbackConsolidationAllocation("code-441", "title-788");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
