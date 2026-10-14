package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineVarianceEngine engine = CreditLineVarianceEngines.defaultCreditLineVarianceEngine();
        CreditLineVariance item = CreditLineVariances.newCreditLineVariance("code-3", "name-633");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
