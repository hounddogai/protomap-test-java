package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDistributionBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredDistributionBudgetEngine engine = TieredDistributionBudgetEngines.defaultTieredDistributionBudgetEngine();
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("code-925", "name-422");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
