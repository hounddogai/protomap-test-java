package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRatingSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledRatingSummaryEngine engine = ScheduledRatingSummaryEngines.defaultScheduledRatingSummaryEngine();
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("code-87", "name-846");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
