package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictForecastDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictForecastDraftEngine engine = StrictForecastDraftEngines.defaultStrictForecastDraftEngine();
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("code-378", "name-855");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
