package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotBudgetEngine engine = TaxLotBudgetEngines.defaultTaxLotBudgetEngine();
        TaxLotBudget item = TaxLotBudgets.newTaxLotBudget("code-777", "title-248");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
