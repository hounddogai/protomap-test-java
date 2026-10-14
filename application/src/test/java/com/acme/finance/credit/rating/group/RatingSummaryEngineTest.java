package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingSummaryEngine engine = RatingSummaryEngines.defaultRatingSummaryEngine();
        RatingSummary item = RatingSummaries.newRatingSummary("code-372", "label-630");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
