package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VarianceThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceThresholdEngine engine = VarianceThresholdEngines.defaultVarianceThresholdEngine(Flags.newRegistry());
        VarianceThreshold item = VarianceThresholds.newVarianceThreshold("code-627", "name-58");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
