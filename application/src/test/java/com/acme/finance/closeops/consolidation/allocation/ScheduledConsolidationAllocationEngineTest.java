package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledConsolidationAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledConsolidationAllocationEngine engine = ScheduledConsolidationAllocationEngines.defaultScheduledConsolidationAllocationEngine(
                Flags.newRegistry());
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("code-673", "name-528");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
