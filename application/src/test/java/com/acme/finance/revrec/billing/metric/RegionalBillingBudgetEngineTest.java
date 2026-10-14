package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalBillingBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalBillingBudgetEngine engine = RegionalBillingBudgetEngines.defaultRegionalBillingBudgetEngine(Flags.newRegistry());
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("code-815", "title-394");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
