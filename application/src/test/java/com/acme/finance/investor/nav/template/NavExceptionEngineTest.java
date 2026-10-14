package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavExceptionEngine engine = NavExceptionEngines.defaultNavExceptionEngine(Flags.newRegistry());
        NavException item = NavExceptions.newNavException("code-6", "name-556");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
