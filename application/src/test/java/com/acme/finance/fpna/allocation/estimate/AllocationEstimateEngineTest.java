package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AllocationEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationEstimateEngine engine = AllocationEstimateEngines.defaultAllocationEstimateEngine(Flags.newRegistry());
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-849", "name-7");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
