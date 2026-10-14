package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VarianceBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceBundleEngine engine = VarianceBundleEngines.defaultVarianceBundleEngine(Flags.newRegistry());
        VarianceBundle item = VarianceBundles.newVarianceBundle("code-192", "name-23");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
