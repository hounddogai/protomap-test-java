package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFilingForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingFilingForecastEngine engine = PendingFilingForecastEngines.defaultPendingFilingForecastEngine();
        PendingFilingForecast item = PendingFilingForecasts.newPendingFilingForecast("code-653", "name-277");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
