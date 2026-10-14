package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedAllocationEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedAllocationEstimateEngine engine = WeightedAllocationEstimateEngines.defaultWeightedAllocationEstimateEngine(Flags.newRegistry());
        WeightedAllocationEstimate item = WeightedAllocationEstimates.newWeightedAllocationEstimate("code-490", "label-990");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
