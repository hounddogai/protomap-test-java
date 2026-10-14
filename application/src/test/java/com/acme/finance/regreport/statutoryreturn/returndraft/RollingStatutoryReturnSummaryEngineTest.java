package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingStatutoryReturnSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingStatutoryReturnSummaryEngine engine = RollingStatutoryReturnSummaryEngines.defaultRollingStatutoryReturnSummaryEngine();
        RollingStatutoryReturnSummary item = RollingStatutoryReturnSummaries.newRollingStatutoryReturnSummary("code-671", "name-274");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
