package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledForecastDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledForecastDraftEngine engine = ScheduledForecastDraftEngines.defaultScheduledForecastDraftEngine();
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("code-920", "name-986");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
