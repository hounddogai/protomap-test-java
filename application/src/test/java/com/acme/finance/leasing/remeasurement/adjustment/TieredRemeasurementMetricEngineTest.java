package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRemeasurementMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredRemeasurementMetricEngine engine = TieredRemeasurementMetricEngines.defaultTieredRemeasurementMetricEngine();
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("code-753", "name-432");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
