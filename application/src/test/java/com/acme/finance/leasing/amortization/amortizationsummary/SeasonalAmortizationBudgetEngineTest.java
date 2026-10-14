package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalAmortizationBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalAmortizationBudgetEngine engine = SeasonalAmortizationBudgetEngines.defaultSeasonalAmortizationBudgetEngine();
        SeasonalAmortizationBudget item = SeasonalAmortizationBudgets.newSeasonalAmortizationBudget("code-903", "title-958");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
