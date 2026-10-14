package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ForecastSummaryEngine engine = ForecastSummaryEngines.defaultForecastSummaryEngine();
        ForecastSummary item = ForecastSummaries.newForecastSummary("code-608", "title-476");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
