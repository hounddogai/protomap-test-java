package com.acme.finance.revrec.performanceobligation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingPerformanceObligationBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingPerformanceObligationBudgetEngine engine = RollingPerformanceObligationBudgetEngines.defaultRollingPerformanceObligationBudgetEngine(
                Flags.newRegistry());
        RollingPerformanceObligationBudget item = RollingPerformanceObligationBudgets.newRollingPerformanceObligationBudget("code-610", "name-716");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
