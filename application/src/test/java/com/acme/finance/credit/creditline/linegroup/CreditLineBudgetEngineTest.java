package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineBudgetEngine engine = CreditLineBudgetEngines.defaultCreditLineBudgetEngine();
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("code-527", "title-115");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
