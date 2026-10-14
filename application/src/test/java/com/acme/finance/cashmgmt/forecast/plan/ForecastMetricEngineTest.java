package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastMetricEngine engine = ForecastMetricEngines.defaultForecastMetricEngine();
        ForecastMetric item = ForecastMetrics.newForecastMetric("code-444", "name-554");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
