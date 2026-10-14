package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VarianceAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceAllocationEngine engine = VarianceAllocationEngines.defaultVarianceAllocationEngine(Flags.newRegistry());
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("code-550", "name-152");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
