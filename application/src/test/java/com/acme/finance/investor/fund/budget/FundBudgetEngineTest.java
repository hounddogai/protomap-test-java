package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundBudgetEngine engine = FundBudgetEngines.defaultFundBudgetEngine();
        FundBudget item = FundBudgets.newFundBudget("code-260", "label-417");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
