package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ConsolidationAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationAllocationEngine engine = ConsolidationAllocationEngines.defaultConsolidationAllocationEngine(Flags.newRegistry());
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("code-125", "title-876");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
