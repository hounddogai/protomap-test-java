package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SweepBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SweepBudgetEngine engine = SweepBudgetEngines.defaultSweepBudgetEngine(Flags.newRegistry());
        SweepBudget item = SweepBudgets.newSweepBudget("code-140", "name-269");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
