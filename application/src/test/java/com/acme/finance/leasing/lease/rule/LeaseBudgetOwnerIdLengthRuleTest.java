package com.acme.finance.leasing.lease.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseBudgetOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        LeaseBudgetOwnerIdLengthRule rule = new LeaseBudgetOwnerIdLengthRule(3600);
        LeaseBudget item = LeaseBudgets.newLeaseBudget("x", "y");
        item.setOwnerId("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
