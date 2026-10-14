package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyAllocationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyAllocationExceptionEngine engine = LegacyAllocationExceptionEngines.defaultLegacyAllocationExceptionEngine(Flags.newRegistry());
        LegacyAllocationException item = LegacyAllocationExceptions.newLegacyAllocationException("code-213", "label-37");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
