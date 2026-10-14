package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendBudgetContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        PrimaryVendorSpendBudgetContactEmailLengthRule rule = new PrimaryVendorSpendBudgetContactEmailLengthRule(16);
        PrimaryVendorSpendBudget item = PrimaryVendorSpendBudgets.newPrimaryVendorSpendBudget("x", "y");
        item.setContactEmail("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
