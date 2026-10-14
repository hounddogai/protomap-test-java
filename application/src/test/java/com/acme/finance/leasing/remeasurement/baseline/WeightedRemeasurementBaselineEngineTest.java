package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedRemeasurementBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedRemeasurementBaselineEngine engine = WeightedRemeasurementBaselineEngines.defaultWeightedRemeasurementBaselineEngine();
        WeightedRemeasurementBaseline item = WeightedRemeasurementBaselines.newWeightedRemeasurementBaseline("code-307", "label-882");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
