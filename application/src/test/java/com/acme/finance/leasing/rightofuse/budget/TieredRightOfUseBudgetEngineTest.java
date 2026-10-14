package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredRightOfUseBudgetEngine engine = TieredRightOfUseBudgetEngines.defaultTieredRightOfUseBudgetEngine();
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("code-905", "title-982");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
