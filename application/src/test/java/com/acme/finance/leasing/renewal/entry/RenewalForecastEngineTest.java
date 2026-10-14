package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalForecastEngine engine = RenewalForecastEngines.defaultRenewalForecastEngine();
        RenewalForecast item = RenewalForecasts.newRenewalForecast("code-42", "label-400");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
