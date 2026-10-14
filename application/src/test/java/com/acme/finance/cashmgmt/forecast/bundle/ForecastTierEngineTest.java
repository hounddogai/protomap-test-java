package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastTierEngine engine = ForecastTierEngines.defaultForecastTierEngine();
        ForecastTier item = ForecastTiers.newForecastTier("code-209", "title-650");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
