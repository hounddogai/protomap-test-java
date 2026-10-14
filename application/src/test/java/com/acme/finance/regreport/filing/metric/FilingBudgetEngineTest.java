package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingBudgetEngine engine = FilingBudgetEngines.defaultFilingBudgetEngine();
        FilingBudget item = FilingBudgets.newFilingBudget("code-192", "title-477");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
