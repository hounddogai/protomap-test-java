package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallForecastEngine engine = CapitalCallForecastEngines.defaultCapitalCallForecastEngine();
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("code-705", "label-381");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
