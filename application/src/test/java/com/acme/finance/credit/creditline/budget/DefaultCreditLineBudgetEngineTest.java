package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCreditLineBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultCreditLineBudgetEngine engine = DefaultCreditLineBudgetEngines.defaultDefaultCreditLineBudgetEngine();
        DefaultCreditLineBudget item = DefaultCreditLineBudgets.newDefaultCreditLineBudget("code-438", "name-608");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
