package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalExceptionEngine engine = RenewalExceptionEngines.defaultRenewalExceptionEngine();
        RenewalException item = RenewalExceptions.newRenewalException("code-918", "title-560");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
