package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AllocationOverrideEngine engine = AllocationOverrideEngines.defaultAllocationOverrideEngine();
        AllocationOverride item = AllocationOverrides.newAllocationOverride("code-787", "name-905");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
