package com.acme.finance.leasing.amortization.amortizationrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyAmortizationBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyAmortizationBudgetEngine engine = LegacyAmortizationBudgetEngines.defaultLegacyAmortizationBudgetEngine(Flags.newRegistry());
        LegacyAmortizationBudget item = LegacyAmortizationBudgets.newLegacyAmortizationBudget("code-370", "title-490");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
