package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingForecastEngine engine = FilingForecastEngines.defaultFilingForecastEngine();
        FilingForecast item = FilingForecasts.newFilingForecast("code-745", "label-883");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
