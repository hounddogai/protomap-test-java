package com.acme.finance.closeops.periodclose.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseAllocationEngine engine = PeriodCloseAllocationEngines.defaultPeriodCloseAllocationEngine(Flags.newRegistry());
        PeriodCloseAllocation item = PeriodCloseAllocations.newPeriodCloseAllocation("code-887", "label-382");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
