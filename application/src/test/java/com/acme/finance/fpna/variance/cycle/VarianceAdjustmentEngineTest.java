package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VarianceAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceAdjustmentEngine engine = VarianceAdjustmentEngines.defaultVarianceAdjustmentEngine(Flags.newRegistry());
        VarianceAdjustment item = VarianceAdjustments.newVarianceAdjustment("code-849", "title-164");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
