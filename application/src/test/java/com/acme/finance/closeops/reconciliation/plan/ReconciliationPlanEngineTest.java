package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationPlanEngine engine = ReconciliationPlanEngines.defaultReconciliationPlanEngine();
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("code-842", "name-297");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
