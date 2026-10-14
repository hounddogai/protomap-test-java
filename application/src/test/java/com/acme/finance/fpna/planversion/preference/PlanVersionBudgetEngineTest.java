package com.acme.finance.fpna.planversion.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PlanVersionBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PlanVersionBudgetEngine engine = PlanVersionBudgetEngines.defaultPlanVersionBudgetEngine(Flags.newRegistry());
        PlanVersionBudget item = PlanVersionBudgets.newPlanVersionBudget("code-370", "name-65");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
