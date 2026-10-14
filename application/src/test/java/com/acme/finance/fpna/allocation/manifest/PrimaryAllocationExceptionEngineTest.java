package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryAllocationExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryAllocationExceptionEngine engine = PrimaryAllocationExceptionEngines.defaultPrimaryAllocationExceptionEngine(Flags.newRegistry());
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("code-199", "name-13");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
