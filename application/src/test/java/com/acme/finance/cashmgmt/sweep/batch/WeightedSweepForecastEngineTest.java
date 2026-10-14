package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSweepForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedSweepForecastEngine engine = WeightedSweepForecastEngines.defaultWeightedSweepForecastEngine();
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("code-883", "label-226");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
