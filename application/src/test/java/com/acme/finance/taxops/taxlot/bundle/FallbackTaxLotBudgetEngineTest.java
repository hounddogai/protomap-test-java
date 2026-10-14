package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackTaxLotBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackTaxLotBudgetEngine engine = FallbackTaxLotBudgetEngines.defaultFallbackTaxLotBudgetEngine(Flags.newRegistry());
        FallbackTaxLotBudget item = FallbackTaxLotBudgets.newFallbackTaxLotBudget("code-693", "label-36");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
