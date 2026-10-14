package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendBudgetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        VendorSpendBudgetRequiredLabelRule rule = new VendorSpendBudgetRequiredLabelRule("vendor spend budget needs a value");
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
