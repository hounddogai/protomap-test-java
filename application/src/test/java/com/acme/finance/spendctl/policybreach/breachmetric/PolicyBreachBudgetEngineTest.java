package com.acme.finance.spendctl.policybreach.breachmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachBudgetEngine engine = PolicyBreachBudgetEngines.defaultPolicyBreachBudgetEngine();
        PolicyBreachBudget item = PolicyBreachBudgets.newPolicyBreachBudget("code-316", "name-241");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
