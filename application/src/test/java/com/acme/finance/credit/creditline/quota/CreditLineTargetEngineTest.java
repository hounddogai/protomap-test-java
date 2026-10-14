package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineTargetEngine engine = CreditLineTargetEngines.defaultCreditLineTargetEngine();
        CreditLineTarget item = CreditLineTargets.newCreditLineTarget("code-416", "title-82");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
