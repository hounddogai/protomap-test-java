package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionBudgetEngine engine = ProvisionBudgetEngines.defaultProvisionBudgetEngine(Flags.newRegistry());
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("code-420", "name-297");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
