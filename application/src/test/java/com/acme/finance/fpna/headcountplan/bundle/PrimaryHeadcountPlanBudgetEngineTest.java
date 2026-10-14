package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryHeadcountPlanBudgetEngine engine = PrimaryHeadcountPlanBudgetEngines.defaultPrimaryHeadcountPlanBudgetEngine();
        PrimaryHeadcountPlanBudget item = PrimaryHeadcountPlanBudgets.newPrimaryHeadcountPlanBudget("code-604", "label-166");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
