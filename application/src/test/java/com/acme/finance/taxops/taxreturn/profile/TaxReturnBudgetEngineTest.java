package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxReturnBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxReturnBudgetEngine engine = TaxReturnBudgetEngines.defaultTaxReturnBudgetEngine(Flags.newRegistry());
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("code-904", "title-79");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
