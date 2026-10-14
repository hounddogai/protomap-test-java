package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalLeaseBudgetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalLeaseBudgetLabelLengthRule rule = new GlobalLeaseBudgetLabelLengthRule(64);
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
