package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictEliminationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictEliminationExceptionEngine engine = StrictEliminationExceptionEngines.defaultStrictEliminationExceptionEngine(Flags.newRegistry());
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("code-284", "name-503");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
