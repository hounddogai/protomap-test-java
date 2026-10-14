package com.acme.finance.cashmgmt.pool.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PoolBudgetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PoolBudgetLabelLengthRule rule = new PoolBudgetLabelLengthRule(86400);
        PoolBudget item = PoolBudgets.newPoolBudget("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
