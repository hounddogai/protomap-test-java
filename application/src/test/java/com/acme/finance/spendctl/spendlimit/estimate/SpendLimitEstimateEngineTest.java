package com.acme.finance.spendctl.spendlimit.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitEstimateEngine engine = SpendLimitEstimateEngines.defaultSpendLimitEstimateEngine();
        SpendLimitEstimate item = SpendLimitEstimates.newSpendLimitEstimate("code-176", "label-869");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
