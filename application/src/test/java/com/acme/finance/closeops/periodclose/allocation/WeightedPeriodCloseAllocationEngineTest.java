package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedPeriodCloseAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedPeriodCloseAllocationEngine engine = WeightedPeriodCloseAllocationEngines.defaultWeightedPeriodCloseAllocationEngine(Flags.newRegistry());
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("code-224", "label-424");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
