package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledForecastGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledForecastGroupEngine engine = ScheduledForecastGroupEngines.defaultScheduledForecastGroupEngine();
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("code-788", "label-12");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
