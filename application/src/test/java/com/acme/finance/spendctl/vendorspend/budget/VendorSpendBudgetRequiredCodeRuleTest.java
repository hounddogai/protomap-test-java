package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VendorSpendBudgetRequiredCodeRule rule = new VendorSpendBudgetRequiredCodeRule("vendor spend budget needs an entry");
        VendorSpendBudget item = VendorSpendBudgets.newVendorSpendBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
