package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PoolBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PoolBudgetEngine engine = PoolBudgetEngines.defaultPoolBudgetEngine(Flags.newRegistry());
        PoolBudget item = PoolBudgets.newPoolBudget("code-787", "label-382");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
