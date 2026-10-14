package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBudgetMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        VendorSpendBudgetMinimumRangeRule rule = new VendorSpendBudgetMinimumRangeRule(9.7, 3686.3);
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("x", "y");
        item.setMinimum(3687.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
