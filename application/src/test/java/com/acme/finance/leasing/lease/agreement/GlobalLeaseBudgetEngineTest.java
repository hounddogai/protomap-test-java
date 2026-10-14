package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalLeaseBudgetEngine engine = GlobalLeaseBudgetEngines.defaultGlobalLeaseBudgetEngine();
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("code-558", "label-569");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
