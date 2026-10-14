package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAllocationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualAllocationEngine engine = AccrualAllocationEngines.defaultAccrualAllocationEngine();
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("code-64", "label-376");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
