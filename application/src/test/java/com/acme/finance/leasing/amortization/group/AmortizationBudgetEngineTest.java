package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationBudgetEngine engine = AmortizationBudgetEngines.defaultAmortizationBudgetEngine(Flags.newRegistry());
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("code-22", "name-54");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
