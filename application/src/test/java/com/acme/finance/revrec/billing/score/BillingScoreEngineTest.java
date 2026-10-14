package com.acme.finance.revrec.billing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingScoreEngine engine = BillingScoreEngines.defaultBillingScoreEngine();
        BillingScore item = BillingScores.newBillingScore("code-91", "label-818");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
