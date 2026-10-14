package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationBudgetEngine engine = ReconciliationBudgetEngines.defaultReconciliationBudgetEngine();
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("code-162", "title-209");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
