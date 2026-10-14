package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictForecastMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictForecastMetricEngine engine = StrictForecastMetricEngines.defaultStrictForecastMetricEngine();
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("code-290", "title-133");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
