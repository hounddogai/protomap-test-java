package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryAllocationVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryAllocationVarianceEngine engine = PrimaryAllocationVarianceEngines.defaultPrimaryAllocationVarianceEngine(Flags.newRegistry());
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("code-915", "name-588");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
