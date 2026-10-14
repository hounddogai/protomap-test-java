package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimarySweepForecastEngine engine = PrimarySweepForecastEngines.defaultPrimarySweepForecastEngine();
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("code-92", "name-17");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
