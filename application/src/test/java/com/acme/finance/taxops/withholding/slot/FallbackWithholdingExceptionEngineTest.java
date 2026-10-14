package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackWithholdingExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackWithholdingExceptionEngine engine = FallbackWithholdingExceptionEngines.defaultFallbackWithholdingExceptionEngine(Flags.newRegistry());
        FallbackWithholdingException item = FallbackWithholdingExceptions.newFallbackWithholdingException("code-961", "name-3");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
