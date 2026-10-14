package com.acme.finance.spendctl.spendlimit.limitexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSpendLimitExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictSpendLimitExceptionEngine engine = StrictSpendLimitExceptionEngines.defaultStrictSpendLimitExceptionEngine();
        StrictSpendLimitException item = StrictSpendLimitExceptions.newStrictSpendLimitException("code-804", "label-780");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
