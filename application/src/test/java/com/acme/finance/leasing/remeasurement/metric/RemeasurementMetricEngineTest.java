package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementMetricEngine engine = RemeasurementMetricEngines.defaultRemeasurementMetricEngine();
        RemeasurementMetric item = RemeasurementMetrics.newRemeasurementMetric("code-465", "name-156");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
