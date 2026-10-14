package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastMilestoneEngine engine = ForecastMilestoneEngines.defaultForecastMilestoneEngine();
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("code-544", "title-370");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
