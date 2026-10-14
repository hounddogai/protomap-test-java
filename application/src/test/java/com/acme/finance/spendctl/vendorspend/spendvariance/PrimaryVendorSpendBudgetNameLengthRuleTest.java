package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendBudgetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryVendorSpendBudgetNameLengthRule rule = new PrimaryVendorSpendBudgetNameLengthRule(86400);
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
