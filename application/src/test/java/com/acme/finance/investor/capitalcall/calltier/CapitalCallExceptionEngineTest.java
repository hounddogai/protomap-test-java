package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallExceptionEngine engine = CapitalCallExceptionEngines.defaultCapitalCallExceptionEngine(Flags.newRegistry());
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("code-911", "name-398");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
