package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendBudgetTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        VendorSpendBudgetTaxRateRangeRule rule = new VendorSpendBudgetTaxRateRangeRule(1.6, 3975.2);
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("x", "y");
        item.setTaxRate(3976.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
