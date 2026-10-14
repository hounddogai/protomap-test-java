package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingNavExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingNavExceptionEngine engine = PendingNavExceptionEngines.defaultPendingNavExceptionEngine();
        PendingNavException item = PendingNavExceptions.newPendingNavException("code-300", "title-985");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
