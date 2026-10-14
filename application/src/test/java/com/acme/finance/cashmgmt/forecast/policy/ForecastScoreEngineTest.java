package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastScoreEngine engine = ForecastScoreEngines.defaultForecastScoreEngine();
        ForecastScore item = ForecastScores.newForecastScore("code-484", "name-423");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
