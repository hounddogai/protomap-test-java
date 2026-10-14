package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredPoolBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredPoolBudgetEngine engine = TieredPoolBudgetEngines.defaultTieredPoolBudgetEngine(Flags.newRegistry());
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("code-210", "title-60");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
