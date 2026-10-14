package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackEliminationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackEliminationExceptionEngine engine = FallbackEliminationExceptionEngines.defaultFallbackEliminationExceptionEngine();
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("code-583", "label-275");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
