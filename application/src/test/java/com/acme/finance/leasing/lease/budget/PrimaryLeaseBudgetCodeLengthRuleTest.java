package com.acme.finance.leasing.lease.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryLeaseBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PrimaryLeaseBudgetCodeLengthRule rule = new PrimaryLeaseBudgetCodeLengthRule(255);
        PrimaryLeaseBudget item = PrimaryLeaseBudgets.newPrimaryLeaseBudget("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
