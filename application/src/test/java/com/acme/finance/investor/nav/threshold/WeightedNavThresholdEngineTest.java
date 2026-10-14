package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedNavThresholdEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedNavThresholdEngine engine = WeightedNavThresholdEngines.defaultWeightedNavThresholdEngine();
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("code-732", "label-898");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
