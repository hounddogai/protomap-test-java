package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineEstimateEngine engine = CreditLineEstimateEngines.defaultCreditLineEstimateEngine();
        CreditLineEstimate item = CreditLineEstimates.newCreditLineEstimate("code-967", "name-409");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
