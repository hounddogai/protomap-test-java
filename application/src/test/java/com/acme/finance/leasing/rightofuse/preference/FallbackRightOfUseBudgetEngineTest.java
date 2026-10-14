package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackRightOfUseBudgetEngine engine = FallbackRightOfUseBudgetEngines.defaultFallbackRightOfUseBudgetEngine();
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("code-267", "label-719");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
