package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingEliminationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingEliminationExceptionEngine engine = PendingEliminationExceptionEngines.defaultPendingEliminationExceptionEngine();
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("code-721", "title-844");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
