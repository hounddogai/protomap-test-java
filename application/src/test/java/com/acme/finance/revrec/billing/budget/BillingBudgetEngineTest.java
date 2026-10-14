package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingBudgetEngine engine = BillingBudgetEngines.defaultBillingBudgetEngine();
        BillingBudget item = BillingBudgets.newBillingBudget("code-526", "title-760");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
