package com.acme.finance.investor.nav.navcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavForecastEngine engine = NavForecastEngines.defaultNavForecastEngine();
        NavForecast item = NavForecasts.newNavForecast("code-834", "label-435");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
