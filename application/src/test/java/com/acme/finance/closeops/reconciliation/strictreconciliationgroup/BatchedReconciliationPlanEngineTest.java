package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedReconciliationPlanEngine engine = BatchedReconciliationPlanEngines.defaultBatchedReconciliationPlanEngine();
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("code-554", "title-225");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
