package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineExceptionEngine engine = CreditLineExceptionEngines.defaultCreditLineExceptionEngine();
        CreditLineException item = CreditLineExceptions.newCreditLineException("code-3", "title-607");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
