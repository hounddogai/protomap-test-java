package com.acme.finance.leasing.lease.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseBudgetCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LeaseBudgetCodeLengthRule rule = new LeaseBudgetCodeLengthRule(16);
        LeaseBudget item = LeaseBudgets.newLeaseBudget("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
