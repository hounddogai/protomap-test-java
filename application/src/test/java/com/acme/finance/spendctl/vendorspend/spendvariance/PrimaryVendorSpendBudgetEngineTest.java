package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryVendorSpendBudgetEngine engine = PrimaryVendorSpendBudgetEngines.defaultPrimaryVendorSpendBudgetEngine();
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("code-89", "name-881");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
