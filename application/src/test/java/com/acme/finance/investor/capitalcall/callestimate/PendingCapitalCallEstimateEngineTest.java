package com.acme.finance.investor.capitalcall.callestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCapitalCallEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingCapitalCallEstimateEngine engine = PendingCapitalCallEstimateEngines.defaultPendingCapitalCallEstimateEngine();
        PendingCapitalCallEstimate item = PendingCapitalCallEstimates.newPendingCapitalCallEstimate("code-38", "title-169");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
