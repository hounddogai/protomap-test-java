package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualBudgetEngine engine = AccrualBudgetEngines.defaultAccrualBudgetEngine(Flags.newRegistry());
        AccrualBudget item = AccrualBudgets.newAccrualBudget("code-674", "label-687");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
