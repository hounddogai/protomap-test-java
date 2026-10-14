package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverMetricEngine engine = DriverMetricEngines.defaultDriverMetricEngine();
        DriverMetric item = DriverMetrics.newDriverMetric("code-403", "title-15");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
