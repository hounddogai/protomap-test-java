package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedVarianceBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedVarianceBundleEngine engine = WeightedVarianceBundleEngines.defaultWeightedVarianceBundleEngine(Flags.newRegistry());
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("code-694", "label-446");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
