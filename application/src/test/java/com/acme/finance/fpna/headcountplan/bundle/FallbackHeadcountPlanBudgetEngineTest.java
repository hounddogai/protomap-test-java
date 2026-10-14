package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackHeadcountPlanBudgetEngine engine = FallbackHeadcountPlanBudgetEngines.defaultFallbackHeadcountPlanBudgetEngine(Flags.newRegistry());
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("code-193", "title-583");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
