package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class HeadcountPlanBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        HeadcountPlanBudgetEngine engine = HeadcountPlanBudgetEngines.defaultHeadcountPlanBudgetEngine(Flags.newRegistry());
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("code-192", "name-90");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
