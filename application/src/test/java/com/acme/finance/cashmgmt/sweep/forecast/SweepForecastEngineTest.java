package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepForecastEngine engine = SweepForecastEngines.defaultSweepForecastEngine();
        SweepForecast item = SweepForecasts.newSweepForecast("code-316", "title-415");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
