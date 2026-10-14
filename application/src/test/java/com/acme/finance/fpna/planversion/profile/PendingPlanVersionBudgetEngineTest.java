package com.acme.finance.fpna.planversion.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingPlanVersionBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingPlanVersionBudgetEngine engine = PendingPlanVersionBudgetEngines.defaultPendingPlanVersionBudgetEngine(Flags.newRegistry());
        PendingPlanVersionBudget item = PendingPlanVersionBudgets.newPendingPlanVersionBudget("code-828", "title-801");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
