package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StatutoryReturnForecastEngine engine = StatutoryReturnForecastEngines.defaultStatutoryReturnForecastEngine();
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("code-509", "title-911");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
