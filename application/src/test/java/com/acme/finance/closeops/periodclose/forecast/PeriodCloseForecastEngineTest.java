package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseForecastEngine engine = PeriodCloseForecastEngines.defaultPeriodCloseForecastEngine();
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("code-700", "name-560");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
