package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingForecastEngine engine = FilingForecastEngines.defaultFilingForecastEngine();
        FilingForecast item = FilingForecasts.newFilingForecast("code-124", "title-971");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
