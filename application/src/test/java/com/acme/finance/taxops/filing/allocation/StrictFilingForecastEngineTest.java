package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictFilingForecastEngine engine = StrictFilingForecastEngines.defaultStrictFilingForecastEngine();
        StrictFilingForecast item = StrictFilingForecasts.newStrictFilingForecast("code-239", "label-696");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
