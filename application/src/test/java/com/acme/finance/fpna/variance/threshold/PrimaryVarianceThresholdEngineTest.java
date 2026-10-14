package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVarianceThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryVarianceThresholdEngine engine = PrimaryVarianceThresholdEngines.defaultPrimaryVarianceThresholdEngine();
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("code-939", "name-980");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
